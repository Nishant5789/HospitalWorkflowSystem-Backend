package com.artem.workflow.repository;

import com.artem.workflow.entity.WorkflowBilling;
import com.artem.workflow.entity.WorkflowCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkflowBillingRepository extends JpaRepository<WorkflowBilling, Long>
{
    Optional<WorkflowBilling> findByWorkflowCase(WorkflowCase workflowCase);
}
