package com.petnest.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.AllArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@AllArgsConstructor
public class SecurityConfiguration {
	private final PasswordEncoder encoder;
	private JwtCustomFilter jwtCustomFilter;
	
	private final CustomAccessDeniedHandler accessDeniedHandler;
	private final CustomAuthenticationEntryPoint authenticationEntryPoint;
	
	@Bean
	SecurityFilterChain configureSecurityFilterChain(HttpSecurity http) throws Exception{
		http.csrf(csrf->csrf.disable());
		http.cors(Customizer.withDefaults());
		http.formLogin(form->form.disable());
		
		http.exceptionHandling(exception->exception
				.authenticationEntryPoint(authenticationEntryPoint)
				.accessDeniedHandler(accessDeniedHandler)
		);
		
		http.authorizeHttpRequests(request -> request
				.requestMatchers("/v*/api-docs/**", "/swagger-ui/**","/users/auth/**","/pets","/pets/*")
				.permitAll()
				// only admin should be allowed to add product
//				.requestMatchers("/products/add"/* ,"/products/delete/**" */).hasRole("ADMIN")
				// only customer can purchase the product
				// any other request - can accessed only by authenticated users
				.anyRequest().authenticated())
				// tell Spring sec - not to create any HttpSession object
				// to store spring security info
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		
		http.addFilterBefore(jwtCustomFilter, UsernamePasswordAuthenticationFilter.class);
		
		return http.build();
	}
	
	@Bean
	AuthenticationManager authenticationManager
	(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
	
	
}
