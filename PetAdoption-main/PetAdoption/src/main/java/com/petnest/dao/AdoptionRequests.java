package com.petnest.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.petnest.entities.AdoptionRequest;

public interface AdoptionRequests extends JpaRepository<AdoptionRequest, Long> {
	
	@Query("SELECT ar FROM AdoptionRequest ar WHERE ar.pet.listedBy.email = :email")
	List<AdoptionRequest> findAllByPetListedByEmail(@Param("email") String email);
	
	List<AdoptionRequest> findByRequestedByEmail(String email);
}
