package com.artem.workflow.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class WorkflowCaseResponse
{

    private Long id;

    private String caseNumber;

    private Long patientId;

    private String patientNumber;

    private String patientName;

    private Long assignedDoctorId;

    private String assignedDoctor;

    private String assignedDepartment;

    private String status;

    private String priority;

    private String remarks;

    private LocalDateTime createdAt;

}