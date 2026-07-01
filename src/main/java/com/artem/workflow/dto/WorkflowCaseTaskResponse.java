package com.artem.workflow.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class WorkflowCaseTaskResponse
{

    private Long caseId;

    private String caseNumber;

    private String patientNumber;

    private String patientName;

    private String currentDepartment;

    private String status;

    private String assignedDoctor;

    private String priority;

    private LocalDateTime assignedDate;

}
