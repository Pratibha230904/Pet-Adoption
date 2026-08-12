package com.petnest.dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddPet {
	@NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Breed is required")
    private String breed;

    @Min(value = 0, message = "Age must be non-negative")
    @Max(value = 50, message = "Age must be realistic (less than or equal to 50)")
    private int age;

    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "Male|Female|Other", message = "Gender must be 'Male', 'Female', or 'Other'")
    private String gender;

    @NotBlank(message = "Health info is required")
    private String healthInfo;

    @NotBlank(message = "Location is required")
    private String location;
    @NotNull(message = "Image is required")
    private MultipartFile image;
}
