package com.artem.workflow.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateBillingRequest
{

    @NotNull
    @DecimalMin("0.0")
    private Double consultationFee;

    @NotNull
    @DecimalMin("0.0")
    private Double medicineFee;

    @NotNull
    @DecimalMin("0.0")
    private Double labFee;

    @NotNull
    @DecimalMin("0.0")
    private Double otherCharges;

    private String paymentStatus;

}