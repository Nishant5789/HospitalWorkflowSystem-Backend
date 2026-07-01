package com.artem.workflow.dto;

import com.artem.workflow.constants.GlobalEnums;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkflowCaseActionRequest
{

    /**
     * REFER_TO_OT
     * CONTINUE_WITHOUT_OT
     * SUBMIT_ASSESSMENT
     * APPROVE_ASSESSMENT
     * REJECT_ASSESSMENT
     * VERIFY_DOCUMENTS
     * PAYMENT_COMPLETED
     * REPORT_PREPARED
     * APPROVE_REPORT
     * REJECT_REPORT
     */
    private GlobalEnums.WorkflowStatus action;

    private String remarks;

}
