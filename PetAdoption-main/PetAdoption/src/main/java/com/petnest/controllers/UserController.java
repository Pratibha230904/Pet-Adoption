package com.petnest.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petnest.dto.AuthResponse;
import com.petnest.dto.PetRequestMessage;
import com.petnest.dto.UserSignIn;
import com.petnest.dto.UserSignUp;
import com.petnest.security.JwtUtils;
import com.petnest.services.UserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

	private UserService service;
	private final AuthenticationManager authManager;
	private JwtUtils jwtutils;
	
	@PostMapping("/auth/signUp")
	public ResponseEntity<?> userSignUp(@Valid @RequestBody UserSignUp dto) {
		//TODO: process POST request
		return ResponseEntity.status(HttpStatus.CREATED).body(service.userSignUp(dto));
	}
	
	@PostMapping("/auth/signIn")
	public ResponseEntity<?> userSignIn(@Valid @RequestBody UserSignIn dto) {
		//TODO: process POST request
		
		UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword());
		
		Authentication successAuth= authManager.authenticate(authToken);
		
		return ResponseEntity.status(HttpStatus.OK).body(new AuthResponse("Login successful",jwtutils.generateJwtToken(successAuth)));
		
	}
	
	@PostMapping("/new-adoption-req/{petId}")
	public ResponseEntity<?> newApplication(@RequestBody PetRequestMessage dto,@PathVariable Long petId,Authentication authentication){
		String email=authentication.getName();
		return ResponseEntity.status(HttpStatus.CREATED).body(service.addNewRequest(petId,email,dto));
	}
	
}
