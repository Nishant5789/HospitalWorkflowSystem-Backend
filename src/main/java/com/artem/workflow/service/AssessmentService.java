package com.artem.workflow.service;

import com.artem.workflow.dto.AssessmentResponse;
import com.artem.workflow.dto.CreateAssessmentRequest;

public interface AssessmentService
{

    AssessmentResponse getAssessment(Long workflowCaseId);

    AssessmentResponse saveDraft(Long workflowCaseId, CreateAssessmentRequest request);

    AssessmentResponse submitAssessment(Long workflowCaseId, CreateAssessmentRequest request);

}