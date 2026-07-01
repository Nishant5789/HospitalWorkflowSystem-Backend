package com.artem.workflow.service;

import com.artem.workflow.dto.AssessmentResponse;
import com.artem.workflow.dto.CreateAssessmentRequest;
import com.artem.workflow.entity.Assessment;
import com.artem.workflow.entity.User;
import com.artem.workflow.entity.WorkflowCase;
import com.artem.workflow.entity.WorkflowHistory;
import com.artem.workflow.repository.AssessmentRepository;
import com.artem.workflow.repository.UserRepository;
import com.artem.workflow.repository.WorkflowCaseRepository;
import com.artem.workflow.repository.WorkflowHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.artem.workflow.constants.GlobalEnums.WorkflowStatus.ASSESSMENT_COMPLETED;

@Service
@RequiredArgsConstructor
public class AssessmentServiceImpl implements AssessmentService {

    private final AssessmentRepository assessmentRepository;

    private final WorkflowCaseRepository workflowCaseRepository;

    private final WorkflowHistoryRepository workflowHistoryRepository;

    private final UserRepository userRepository;

    @Override
    public AssessmentResponse getAssessment(Long workflowCaseId)
    {

        WorkflowCase workflowCase = workflowCaseRepository
                .findById(workflowCaseId)
                .orElseThrow(() ->
                        new RuntimeException("Workflow case not found"));

        Assessment assessment = assessmentRepository
                .findByWorkflowCase(workflowCase)
                .orElseThrow(() ->
                        new RuntimeException("Assessment not found"));

        return mapToResponse(assessment);

    }

    @Override
    public AssessmentResponse saveDraft(Long workflowCaseId, CreateAssessmentRequest request)
    {

        WorkflowCase workflowCase = workflowCaseRepository
                .findById(workflowCaseId)
                .orElseThrow(() ->
                        new RuntimeException("Workflow Case not found"));

        Assessment assessment = assessmentRepository
                .findByWorkflowCase(workflowCase)
                .orElse(null);

        if (assessment == null)
        {
            assessment = new Assessment();
            assessment.setWorkflowCase(workflowCase);
        }

        assessment.setAssessmentNotes(request.getAssessmentNotes());
        assessment.setDiagnosis(request.getDiagnosis());
        assessment.setRecommendedTreatment(request.getRecommendedTreatment());

        assessment.setStatus(Assessment.AssessmentStatus.DRAFT);

        /*
         * Replace this with the logged-in user later.
         */
        User user = userRepository.findById(1L)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        assessment.setAssessedBy(user);

        assessment.setAssessedAt(LocalDateTime.now());

        assessment = assessmentRepository.save(assessment);

        return mapToResponse(assessment);

    }

    @Override
    public AssessmentResponse submitAssessment(Long workflowCaseId, CreateAssessmentRequest request)
    {

        WorkflowCase workflowCase = workflowCaseRepository
                .findById(workflowCaseId)
                .orElseThrow(() ->
                        new RuntimeException("Workflow case not found"));

        Assessment assessment = assessmentRepository
                .findByWorkflowCase(workflowCase)
                .orElse(null);

        if (assessment == null) {
            assessment = new Assessment();
            assessment.setWorkflowCase(workflowCase);
        }

        assessment.setAssessmentNotes(request.getAssessmentNotes());
        assessment.setDiagnosis(request.getDiagnosis());
        assessment.setRecommendedTreatment(request.getRecommendedTreatment());

        assessment.setStatus(Assessment.AssessmentStatus.SUBMITTED);

        User user = userRepository.findById(1L)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        assessment.setAssessedBy(user);
        assessment.setAssessedAt(LocalDateTime.now());

        assessment = assessmentRepository.save(assessment);

        String previousDepartment = workflowCase.getCurrentDepartment();
        String previousStatus = workflowCase.getStatus().name();

        workflowCase.setCurrentDepartment("MRD");

        workflowCase.setStatus(ASSESSMENT_COMPLETED);

        workflowCaseRepository.save(workflowCase);

        WorkflowHistory history = new WorkflowHistory();

        history.setWorkflowCaseId(workflowCase.getId());

        history.setAction("SUBMIT_ASSESSMENT");

        history.setFromDepartment(previousDepartment);

        history.setToDepartment("OPD");

        history.setPreviousStatus(previousStatus);

        history.setCurrentStatus(ASSESSMENT_COMPLETED.name());

        history.setRemarks("Assessment submitted by OT Doctor");

        history.setPerformedBy(user.getId());

        history.setPerformedAt(LocalDateTime.now());

        workflowHistoryRepository.save(history);

        return mapToResponse(assessment);

    }

    private AssessmentResponse mapToResponse(Assessment assessment)
    {

        WorkflowCase workflowCase = assessment.getWorkflowCase();

        return AssessmentResponse.builder()
                .id(assessment.getId())
                .workflowCaseId(workflowCase.getId())
                .caseNumber(workflowCase.getCaseNumber())
//                .patientNumber(workflowCase.getPatient().getPatientNumber())
//                .patientName(
//                        workflowCase.getPatient().getFirstName()
//                                + " "
//                                + workflowCase.getPatient().getLastName())
                .assessmentNotes(assessment.getAssessmentNotes())
                .diagnosis(assessment.getDiagnosis())
                .recommendedTreatment(assessment.getRecommendedTreatment())
                .status(assessment.getStatus().name())
                .assessedBy(assessment.getAssessedBy().getId())
                .assessedByName(assessment.getAssessedBy().getUsername())
                .assessedAt(assessment.getAssessedAt())
                .build();
    }
}
