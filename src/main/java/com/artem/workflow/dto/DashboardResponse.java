package com.artem.workflow.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class DashboardResponse
{

    private Long totalPatients;

    private Long totalWorkflowCases;

    private Long pendingCases;

    private Long completedCases;

//    private List<WorkflowCaseResponse> recentWorkflows;

    private List<WorkflowCaseTaskResponse> todayTasks;

}
