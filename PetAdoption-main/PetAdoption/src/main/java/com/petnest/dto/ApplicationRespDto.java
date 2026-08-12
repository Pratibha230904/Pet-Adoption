package com.petnest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationRespDto {
	private Long requestId;
    private String petName;
    private String requestedByName;
    private String requestedByEmail;
    private String message;
    private String status;
}
