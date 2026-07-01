package com.artem.workflow.repository;

import com.artem.workflow.entity.WorkflowHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkflowHistoryRepository extends JpaRepository<WorkflowHistory, Long>
{

    List<WorkflowHistory> findByWorkflowCaseIdOrderByPerformedAtAsc(Long workflowCaseId);

}
