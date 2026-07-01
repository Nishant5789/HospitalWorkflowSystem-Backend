package com.artem.workflow.dto;

import com.artem.workflow.constants.GlobalEnums.BloodGroup;
import com.artem.workflow.constants.GlobalEnums.Gender;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreatePatientRequest
{

    @NotBlank
    private String firstName;

    private String lastName;

    private Gender gender;

    private LocalDate dateOfBirth;

    @NotBlank
    private String mobileNumber;

    private String email;

    private BloodGroup bloodGroup;

    private String address;
}