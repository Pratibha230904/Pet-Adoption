package com.petnest.dao;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.petnest.dto.PetResponseDto;
import com.petnest.entities.Pet;
import com.petnest.entities.PetStatus;

@Repository
public interface PetDao extends JpaRepository<Pet, Long> {
	
	boolean existsById(Long id);
	
	@Query("SELECT new com.petnest.dto.PetResponseDto(p.id, p.name, p.breed, p.age, p.gender, " +
	           "p.healthInfo, p.image, p.location, p.status) FROM Pet p")
	    List<PetResponseDto> findAllPetsWithoutAssociations();
	
	@Query("SELECT new com.petnest.dto.PetResponseDto(p.id, p.name, p.breed, p.age, p.gender, " +
	           "p.healthInfo, p.image, p.location, p.status) FROM Pet p WHERE p.id=:petId")
	PetResponseDto findPetById(Long petId);
	
	List<Pet> findByListedByEmailNotAndStatus(String email, PetStatus status);
	
	List<Pet> findByListedByEmail(String email);

}


