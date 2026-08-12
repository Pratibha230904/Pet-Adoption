package com.petnest.security;

import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Configuration
public class AppConfiguration {

	@Value("${cloudinary.cloud.name}")
	private String cloudName;
	@Value("${cloudinary.api.key}")
	private String apiKey;
	@Value("${cloudinary.api.secret}")
	private String apiSecret;

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean // singleton n eager spring bean
	ModelMapper modelMapper() {
		System.out.println("creating model mapper");
		// later we will configure ModelMapper bean ....
		ModelMapper mapper = new ModelMapper();
		/*
		 * to specify to ModelMapper - transfer only MATCHING props from src->dest
		 */
		mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT)
				/*
				 * to specify to ModelMapper - do not transfer nulls
				 */
				.setPropertyCondition(Conditions.isNotNull());
		return mapper;

	}
	

	@Bean
	Cloudinary cloudinary() {
		return new Cloudinary(ObjectUtils.asMap("cloud_name", cloudName, "api_key", apiKey, "api_secret", apiSecret)

		);
	}
}
