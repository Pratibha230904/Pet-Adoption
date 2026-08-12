package com.petnest.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AllApplicationDto {
    private String petName;
    private String listedBy;
    private String requestedBy;
    private LocalDate date;
    private String status;
}
