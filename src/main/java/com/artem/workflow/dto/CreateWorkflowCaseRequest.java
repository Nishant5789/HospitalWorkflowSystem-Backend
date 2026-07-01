package com.artem.workflow.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateWorkflowCaseRequest
{

    @NotNull
    private Long patientId;

    @NotNull
    private Long assignedDoctorId;

    private String priority;

    private String remarks;
}