package com.petnest.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MyApplicationRespDto {
	private Long requestId;
    private String petName;
    private String requestedByName;
    private String requestedByEmail;
    private String message;
    private String status;
    private LocalDate date;
}
