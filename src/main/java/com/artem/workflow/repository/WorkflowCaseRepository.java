package com.artem.workflow.repository;

import com.artem.workflow.constants.GlobalEnums;
import com.artem.workflow.entity.WorkflowCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkflowCaseRepository extends JpaRepository<WorkflowCase, Long>
{
    List<WorkflowCase> findByCurrentDepartment(String department);

    long countByStatus(GlobalEnums.WorkflowStatus workflowStatus);

    List<WorkflowCase> findTop5ByOrderByCreatedAtDesc();

    List<WorkflowCase> findTop5ByOrderByUpdatedAtDesc();
}
