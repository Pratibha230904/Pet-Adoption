package com.petnest.services;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.petnest.customeException.ApiException;
import com.petnest.customeException.ResourceNotFoundException;
import com.petnest.dao.PetDao;
import com.petnest.dao.UserDao;
import com.petnest.dto.AddPet;
import com.petnest.dto.ApiResponse;
import com.petnest.dto.PetResponseDto;
import com.petnest.entities.Pet;
import com.petnest.entities.PetStatus;
import com.petnest.entities.User;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class PetServiceImpl implements PetService {
	private final PetDao petDao;
	private final UserDao userDao;
	private final ModelMapper mapper;
	private final ImageService imageService;

	@Override
	public ApiResponse addNewPet(AddPet dto,String email) {
		Pet pet=mapper.map(dto, Pet.class);
		String fileName=UUID.randomUUID().toString();
		System.out.println(dto.getImage().getOriginalFilename());
		String imageUrl=imageService.uploadImage(dto.getImage(),fileName);
		
		pet.setCloudinaryPublicId(fileName);
		pet.setImage(imageUrl);
		pet.setStatus(PetStatus.AVAILABLE);
		
		User user=userDao.findByEmail(email).orElseThrow(()->new RuntimeException("Invalid User"));
		user.addPet(pet);
		
		if(petDao.save(pet) == null) {
			throw new ApiException("Not able to add Pet");
		}
		return new ApiResponse("Added new pet for adoption");
	}

	@Transactional(readOnly = true)
	@Override
	public List<PetResponseDto> getAll() {
		
		return petDao.findAllPetsWithoutAssociations();
	}

	@Override
	public PetResponseDto getPet(Long petId) {
		if(!petDao.existsById(petId)) {
			throw new ResourceNotFoundException("Invalid PetId");
		}
		return petDao.findPetById(petId);
	}

	@Override
	public List<PetResponseDto> getAllAvailablePets(String email) {
		List<Pet> pets=petDao.findByListedByEmailNotAndStatus(email, PetStatus.AVAILABLE);
		
		List<PetResponseDto> response=pets.stream()
				.map(p-> new PetResponseDto(p.getId(),p.getName(), p.getBreed(), p.getAge(), p.getGender(), p.getHealthInfo(), p.getImage(), p.getLocation(), p.getStatus()))
				.collect(Collectors.toList());
				
		return response;
	}

	@Override
	public List<PetResponseDto> getMyPets(String email) {
		List<Pet> pets=petDao.findByListedByEmail(email);
		List<PetResponseDto> response=pets.stream()
				.map(p-> new PetResponseDto(p.getId(),p.getName(), p.getBreed(), p.getAge(), p.getGender(), p.getHealthInfo(), p.getImage(), p.getLocation(), p.getStatus()))
				.collect(Collectors.toList());
				
		return response;
	}
	
	
}
