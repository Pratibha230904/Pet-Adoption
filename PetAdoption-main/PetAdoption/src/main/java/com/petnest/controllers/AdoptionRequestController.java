package com.petnest.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petnest.services.AdoptionRequestService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/applications")
@AllArgsConstructor
public class AdoptionRequestController {
	
	private AdoptionRequestService requestService;
	
	@GetMapping("/pet-applications")
	public ResponseEntity<?> newApplication(Authentication authentication){
		String email=authentication.getName();
		return ResponseEntity.status(HttpStatus.OK).body(requestService.getAllUserRequests(email));
	}
	
	@PutMapping("/application-approve/{reqId}")
	public ResponseEntity<?> pendingApprovals(Authentication authentication,@PathVariable Long reqId){
		String email=authentication.getName();
		System.out.println(email);
		return ResponseEntity.status(HttpStatus.OK).body(requestService.approveApplication(reqId,email));
	}
	
	@GetMapping("/my-applications")
	public ResponseEntity<?> myApplications(Authentication authentication){
		String email=authentication.getName();
		System.out.println(email);
		return ResponseEntity.status(HttpStatus.OK).body(requestService.getMyApplications(email));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/admin/all-applications")
	public ResponseEntity<?> allApplications(){
		return ResponseEntity.status(HttpStatus.OK).body(requestService.getAllApplication());
	}
	
	@DeleteMapping("/delete/{applId}")
	public ResponseEntity<?> revokeApplication(@PathVariable Long applId ,Authentication authentication){
		String email=authentication.getName();
		return ResponseEntity.status(HttpStatus.OK).body(requestService.deleteMyAppl(applId,email));
	}
	
}
