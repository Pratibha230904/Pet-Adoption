package com.petnest.services;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.petnest.customeException.AuthFailureException;
import com.petnest.customeException.ResourceNotFoundException;
import com.petnest.dao.AdoptionRequests;
import com.petnest.dao.UserDao;
import com.petnest.dto.AllApplicationDto;
import com.petnest.dto.ApiResponse;
import com.petnest.dto.ApplicationRespDto;
import com.petnest.dto.MyApplicationRespDto;
import com.petnest.entities.AdoptionRequest;
import com.petnest.entities.PetStatus;
import com.petnest.entities.RequestStatus;
import com.petnest.entities.User;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class AdoptionRequestServiceImpl implements AdoptionRequestService {
	private final UserDao userDao;
	private final AdoptionRequests requestDao;

	@Override
	public List<ApplicationRespDto> getAllUserRequests(String email) {
		
		List<AdoptionRequest> requests=requestDao.findAllByPetListedByEmail(email);
		
		List<ApplicationRespDto> response=requests.stream()
				.map(req-> new ApplicationRespDto(req.getId(),
						req.getPet().getName(),
						req.getRequestedBy().getFirstName()+" "+req.getRequestedBy().getLastName(),
						req.getRequestedBy().getEmail(),
						req.getMessage(),
						req.getStatus().name()
						))
				.collect(Collectors.toList());
		return response;
	}

	@Override
	public ApiResponse approveApplication(Long reqId,String email) {
		
		AdoptionRequest request=requestDao.findById(reqId).orElseThrow(()-> new ResourceNotFoundException("Application not Found"));
		User user=userDao.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("Invalid User for approval"));
		request.setApprovedBy(user);
		request.setStatus(RequestStatus.APPROVED);
		request.getPet().setStatus(PetStatus.ADOPTED); 
		return new ApiResponse("Request Approved");
	}

	@Override
	public List<MyApplicationRespDto> getMyApplications(String email) {
		List<AdoptionRequest> requests=requestDao.findByRequestedByEmail(email);
		
		List<MyApplicationRespDto> response=requests.stream()
				.map(req-> new MyApplicationRespDto(
						req.getId(), 
						req.getPet().getName(), 
						req.getRequestedBy().getFirstName()+" "+req.getRequestedBy().getLastName(), 
						req.getRequestedBy().getEmail(), 
						req.getMessage(),
						req.getStatus().name(), 
						req.getCreationDate()))
				.collect(Collectors.toList());
		return response;
	}

	@Override
	public List<AllApplicationDto> getAllApplication() {
		List<AdoptionRequest> requests=requestDao.findAll();
		List<AllApplicationDto> response=requests.stream()
				.map(req-> new AllApplicationDto(req.getPet().getName(),
						req.getPet().getListedBy().getFirstName()+" "+req.getPet().getListedBy().getLastName(),
						req.getRequestedBy().getFirstName()+" "+req.getRequestedBy().getLastName(),
						req.getCreationDate(),
						req.getStatus().name()))
				.collect(Collectors.toList());
		return response;
	}

	@Override
	public ApiResponse deleteMyAppl(Long applId, String email) {
		AdoptionRequest request=requestDao.findById(applId).orElseThrow(()->new ResourceNotFoundException("Inavlid application Id"));
		if(!request.getRequestedBy().getEmail().equals(email)) {
			throw new AuthFailureException("Invalid User to delete application");
		}
		
		if(request.getStatus().name().equals("APPROVED")) {
			return new ApiResponse("Cannot revert an APPROVED application");
		}
		
		requestDao.delete(request);
		return new ApiResponse("Application has been revoked");
	}

	
	

	
	

}
