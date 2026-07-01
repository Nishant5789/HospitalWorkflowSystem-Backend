package com.artem.workflow.service;

import com.artem.workflow.dto.*;
import com.artem.workflow.entity.WorkflowCase;

import java.util.List;

public interface WorkflowCaseService
{

    WorkflowCaseResponse create(CreateWorkflowCaseRequest request);

    List<WorkflowCaseResponse> getAll();

    WorkflowCaseResponse getById(Long id);

    List<WorkflowCaseTaskResponse> getMyTasks(String department);

    DashboardResponse getDashboard();

    WorkflowCaseDashboardResponse getDashboard(String department);

    WorkflowCaseResponse performAction(Long caseId, WorkflowCaseActionRequest request);

    List<WorkflowHistoryResponse> getHistory(Long caseId);

    void saveHistory(WorkflowCase workflowCase, String action, String fromDepartment, String toDepartment, String previousStatus, String currentStatus, String remarks, Long performedBy);

    BillingResponse generateBill(Long workflowId, CreateBillingRequest request);

    BillingResponse getBill(Long workflowId);

    WorkflowCaseResponse completeWorkflow(Long workflowId);

}