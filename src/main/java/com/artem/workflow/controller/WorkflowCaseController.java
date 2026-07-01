package com.artem.workflow.controller;


import com.artem.workflow.dto.*;
import com.artem.workflow.service.WorkflowCaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workflow-cases")
@RequiredArgsConstructor
public class WorkflowCaseController
{

    private final WorkflowCaseService service;

    @PostMapping
    public WorkflowCaseResponse create(@RequestBody CreateWorkflowCaseRequest request)
    {
        return service.create(request);
    }

    @GetMapping
    public List<WorkflowCaseResponse> getAll()
    {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public WorkflowCaseResponse getById(@PathVariable Long id)
    {
        return service.getById(id);
    }

    @GetMapping("/my-tasks")
    public List<WorkflowCaseTaskResponse> myTasks(@RequestParam String department)
    {
        return service.getMyTasks(department);
    }

    @GetMapping("/main-dashboard")
    public DashboardResponse dashboard()
    {
        return service.getDashboard();
    }

    @GetMapping("/dashboard")
    public WorkflowCaseDashboardResponse dashboard(@RequestParam String department)
    {
        return service.getDashboard(department);
    }

    @PostMapping("/{id}/action")
    public WorkflowCaseResponse action(@PathVariable Long id,
                                       @RequestBody WorkflowCaseActionRequest request)
    {
        return service.performAction(id, request);
    }

    @GetMapping("/{id}/history")
    public List<WorkflowHistoryResponse> history(@PathVariable Long id)
    {
        return service.getHistory(id);
    }

    @PostMapping("/{id}/billing")
    public BillingResponse generateBill(@PathVariable Long id, @RequestBody CreateBillingRequest request)
    {
        return service.generateBill(id, request);
    }

    @GetMapping("/{id}/billing")
    public BillingResponse getBill(@PathVariable Long id)
    {
        return service.getBill(id);
    }

    @PostMapping("/{id}/complete")
    public WorkflowCaseResponse completeWorkflow(@PathVariable Long id)
    {
        return service.completeWorkflow(id);
    }

}