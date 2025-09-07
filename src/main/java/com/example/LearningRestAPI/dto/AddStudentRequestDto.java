package com.example.LearningRestAPI.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentRequestDto {


    @NotBlank(message = "Name is required")//validations fro name
    @Size(min = 10, max=50, message = "Name should be length is  3 to 30 character")//size validation
    private String name;

    @Email//email validation
    @NotBlank(message = "Email is required") //validation
    private String email;
}
