package com.artem.workflow.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAssessmentRequest
{

    @NotBlank(message = "Assessment notes are required")
    private String assessmentNotes;

    @NotBlank(message = "Diagnosis is required")
    private String diagnosis;

    @NotBlank(message = "Recommended treatment is required")
    private String recommendedTreatment;

}