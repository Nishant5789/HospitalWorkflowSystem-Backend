package com.artem.workflow.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class BillingResponse
{

    private Long id;

    private Long workflowCaseId;

    private String caseNumber;

    private String patientNumber;

    private String patientName;

    private Double consultationFee;

    private Double medicineFee;

    private Double labFee;

    private Double otherCharges;

    private Double totalAmount;

    private String paymentStatus;

    private LocalDateTime billedAt;

}