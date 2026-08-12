package com.petnest.controllers;



import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petnest.dto.AddPet;
import com.petnest.services.PetService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/pets")
@AllArgsConstructor
public class PetController {
	private final PetService service;
	
	@PostMapping(value = "/addPet",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addPet(@Valid @ModelAttribute AddPet dto, Authentication authentication){
		String email=authentication.getName();
		return ResponseEntity.status(HttpStatus.CREATED).body(service.addNewPet(dto,email));

	}
	
	@GetMapping
	public ResponseEntity<?> getAllPets(){
		return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
	}
	
	@GetMapping("/{petId}")
	public ResponseEntity<?> getPetById(@PathVariable Long petId){
		return ResponseEntity.status(HttpStatus.OK).body(service.getPet(petId));
	}
	
	@GetMapping("/user/available-pets")
	public ResponseEntity<?> avialablePets(Authentication authentication){
		String email=authentication.getName();
		return ResponseEntity.status(HttpStatus.OK).body(service.getAllAvailablePets(email));
	}
	
	@GetMapping("/user/myPets")
	public ResponseEntity<?> myPets(Authentication authentication){
		String email=authentication.getName();
		return ResponseEntity.status(HttpStatus.OK).body(service.getMyPets(email));
	}
}
