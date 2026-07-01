package com.artem.workflow.dto;

import com.artem.workflow.constants.GlobalEnums.BloodGroup;
import com.artem.workflow.constants.GlobalEnums.Gender;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class PatientResponse
{

    private Long id;

    private String patientNumber;

    private String firstName;

    private String lastName;

    private Gender gender;

    private LocalDate dateOfBirth;

    private String mobileNumber;

    private String email;

    private BloodGroup bloodGroup;

    private String address;

}
