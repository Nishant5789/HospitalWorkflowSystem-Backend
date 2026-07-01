package com.artem.workflow.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class WorkflowCaseDashboardResponse
{
    private Long totalCases;

    private Long pendingCases;

    private Long completedCases;

    private Long myAssignedCases;
}
