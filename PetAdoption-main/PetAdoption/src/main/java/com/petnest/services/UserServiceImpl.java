package com.petnest.services;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.petnest.customeException.ApiException;
import com.petnest.customeException.ResourceNotFoundException;
import com.petnest.dao.AdoptionRequests;
import com.petnest.dao.PetDao;
import com.petnest.dao.UserDao;
import com.petnest.dto.ApiResponse;
import com.petnest.dto.PetRequestMessage;
import com.petnest.dto.UserSignUp;
import com.petnest.entities.AdoptionRequest;
import com.petnest.entities.Pet;
import com.petnest.entities.RequestStatus;
import com.petnest.entities.Role;
import com.petnest.entities.User;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService{
	private final PetDao petDao;
	private final UserDao dao;
	private final AdoptionRequests reqDao;
	private final ModelMapper mapper;
	private final PasswordEncoder passwordEncoder;

	@Override
	public ApiResponse userSignUp(UserSignUp dto) {
		if(dao.existsByEmail(dto.getEmail())) {
			throw new ApiException("User already exist!");
		}
		
		User user=mapper.map(dto, User.class);
		
		user.setRole(Role.ROLE_USER);
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		
		dao.save(user);
		return new ApiResponse("User Registration Successfull");
	}

	@Override
	public ApiResponse addNewRequest(Long petId, String email,PetRequestMessage dto) {
		if(!petDao.existsById(petId)) {
			throw new ResourceNotFoundException("Invalid PetID");
		}
		
		Pet pet=petDao.findById(petId).orElseThrow(()->new ResourceNotFoundException("Invalid User"));
		User user=dao.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("Invalid User"));
		
		AdoptionRequest request=new AdoptionRequest();
		request.setMessage(dto.getMessage());
		
		pet.addNewRequest(request);
		user.addAdoptionRequest(request);
		
		request.setStatus(RequestStatus.PENDING);
		reqDao.save(request);
		return new ApiResponse("new Request Applied");
	}

}
