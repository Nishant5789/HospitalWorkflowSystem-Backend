package com.artem.workflow.constants;

public final class GlobalEnums
{

    private GlobalEnums()
    {
    }

    public enum Gender
    {
        MALE,
        FEMALE,
        OTHER
    }

    public enum BloodGroup
    {
        A_POSITIVE,
        A_NEGATIVE,
        B_POSITIVE,
        B_NEGATIVE,
        AB_POSITIVE,
        AB_NEGATIVE,
        O_POSITIVE,
        O_NEGATIVE
    }

    public enum UserStatus
    {
        ACTIVE,
        INACTIVE
    }

    public enum PatientStatus
    {
        REGISTERED,
        IN_PROGRESS,
        COMPLETED
    }

    public enum WorkflowStatus
    {
        REGISTERED,
        REFERRED_FOR_ASSESSMENT,
        ASSESSMENT_COMPLETED,
        APPROVED,
        REJECTED,
        REASSESSMENT_REQUIRED,
        READY_FOR_BILLING,
        PAYMENT_PENDING,
        PAYMENT_COMPLETED,
        REPORT_PREPARED,
        REPORT_APPROVED,
        REPORT_CORRECTION_REQUIRED,
        PENDING_DOCUMENTS,
        COMPLETED
    }

    public enum PaymentStatus
    {
        PENDING,
        PAID,
        FAILED,
        REFUNDED
    }

}