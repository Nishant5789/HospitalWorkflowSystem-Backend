package com.artem.workflow.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class AssessmentResponse
{

    private Long id;

    private Long workflowCaseId;

    private String caseNumber;

//    private String patientNumber;
//
//    private String patientName;

    private String assessmentNotes;

    private String diagnosis;

    private String recommendedTreatment;

    private String status;

    private Long assessedBy;

    private String assessedByName;

    private LocalDateTime assessedAt;

}