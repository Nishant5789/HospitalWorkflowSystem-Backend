package com.artem.workflow.repository;


import com.artem.workflow.entity.Assessment;
import com.artem.workflow.entity.WorkflowCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AssessmentRepository extends JpaRepository<Assessment, Long>
{

    Optional<Assessment> findByWorkflowCase(WorkflowCase workflowCase);

    boolean existsByWorkflowCase(WorkflowCase workflowCase);

}