package com.artem.workflow.controller;

import com.artem.workflow.dto.AssessmentResponse;
import com.artem.workflow.dto.CreateAssessmentRequest;
import com.artem.workflow.service.AssessmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workflow-cases")
@RequiredArgsConstructor
public class AssessmentController
{

    private final AssessmentService assessmentService;

    @GetMapping("/{caseId}/assessment")
    public AssessmentResponse getAssessment(@PathVariable Long caseId)
    {
        return assessmentService.getAssessment(caseId);
    }

    @PostMapping("/{caseId}/assessment/draft")
    public AssessmentResponse saveDraft(@PathVariable Long caseId, @Valid @RequestBody CreateAssessmentRequest request)
    {
        return assessmentService.saveDraft(caseId, request);
    }

    @PostMapping("/{caseId}/assessment/submit")
    public AssessmentResponse submitAssessment(@PathVariable Long caseId, @Valid @RequestBody CreateAssessmentRequest request)
    {
        return assessmentService.submitAssessment(caseId, request);
    }

}
