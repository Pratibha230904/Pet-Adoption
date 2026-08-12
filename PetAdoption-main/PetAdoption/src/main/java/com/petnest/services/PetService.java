package com.petnest.services;

import java.util.List;

import com.petnest.dto.AddPet;
import com.petnest.dto.ApiResponse;
import com.petnest.dto.PetResponseDto;

public interface PetService {

	ApiResponse addNewPet(AddPet dto, String email);

	List<PetResponseDto> getAll();

	PetResponseDto getPet(Long petId);

	List<PetResponseDto> getAllAvailablePets(String email);

	List<PetResponseDto> getMyPets(String email);

}
