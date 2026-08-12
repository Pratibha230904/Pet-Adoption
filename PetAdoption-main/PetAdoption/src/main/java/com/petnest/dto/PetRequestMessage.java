package com.petnest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PetRequestMessage {
	@NotBlank(message = "Please add message for adoption")
	String message;
}
