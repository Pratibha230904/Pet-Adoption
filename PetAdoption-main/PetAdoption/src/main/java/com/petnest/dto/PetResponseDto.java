package com.petnest.dto;

import com.petnest.entities.PetStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PetResponseDto {
	private Long id;
    private String name;
    private String breed;
    private int age;
    private String gender;
    private String healthInfo;
    private String image;
    private String location;
    private PetStatus status;
}
