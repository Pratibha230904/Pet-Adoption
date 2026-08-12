package com.petnest.services;

import java.util.List;

import com.petnest.dto.AllApplicationDto;
import com.petnest.dto.ApiResponse;
import com.petnest.dto.ApplicationRespDto;
import com.petnest.dto.MyApplicationRespDto;

public interface AdoptionRequestService {

	List<ApplicationRespDto> getAllUserRequests(String email);


	ApiResponse approveApplication(Long reqId, String email);


	List<MyApplicationRespDto> getMyApplications(String email);


	List<AllApplicationDto> getAllApplication();


	ApiResponse deleteMyAppl(Long applId, String email);

}
