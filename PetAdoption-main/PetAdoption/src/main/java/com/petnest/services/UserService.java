 package com.petnest.services;

import com.petnest.dto.ApiResponse;
import com.petnest.dto.PetRequestMessage;
import com.petnest.dto.UserSignUp;


public interface UserService {

	ApiResponse userSignUp( UserSignUp dto);

	ApiResponse addNewRequest(Long petId, String email, PetRequestMessage dto);


}
