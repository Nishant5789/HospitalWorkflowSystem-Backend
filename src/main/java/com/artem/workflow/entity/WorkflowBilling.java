package com.artem.workflow.entity;

import com.artem.workflow.constants.GlobalEnums;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "workflow_billing")
@Getter
@Setter
public class WorkflowBilling
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "workflow_case_id", nullable = false)
    private WorkflowCase workflowCase;

    private Double consultationFee;

    private Double medicineFee;

    private Double labFee;

    private Double otherCharges;

    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    private GlobalEnums.PaymentStatus paymentStatus;

    private LocalDateTime billedAt;

}