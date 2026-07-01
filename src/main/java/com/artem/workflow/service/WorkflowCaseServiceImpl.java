package com.artem.workflow.service;


import com.artem.workflow.constants.GlobalEnums;
import com.artem.workflow.dto.*;
import com.artem.workflow.entity.*;
import com.artem.workflow.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkflowCaseServiceImpl implements WorkflowCaseService
{

    private final WorkflowCaseRepository repository;

    private final WorkflowHistoryRepository workflowHistoryRepository;

    private final PatientRepository patientRepository;

    private final UserRepository userRepository;

    private final WorkflowBillingRepository workflowBillingRepository;

    public WorkflowCaseResponse create(CreateWorkflowCaseRequest request)
    {

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        User doctor = userRepository.findById(request.getAssignedDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        WorkflowCase wc = new WorkflowCase();

        wc.setCaseNumber(generateCaseNumber());

        wc.setPatient(patient);

        wc.setAssignedDoctor(doctor);

        wc.setPriority(request.getPriority());

        wc.setRemarks(request.getRemarks());

        wc.setStatus(GlobalEnums.WorkflowStatus.REGISTERED);

        wc.setCurrentDepartment("OPD");

        wc.setCreatedAt(LocalDateTime.now());

        wc = repository.save(wc);

        return mapToResponse(wc);

    }

    public List<WorkflowCaseResponse> getAll()
    {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    @Override
    public WorkflowCaseResponse getById(Long id)
    {

        WorkflowCase wc = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workflow Case not found"));

        return mapToResponse(wc);

    }

    @Override
    public List<WorkflowCaseTaskResponse> getMyTasks(String department)
    {

        return repository.findByCurrentDepartment(department)
                .stream()
                .map(this::mapToTask)
                .toList();

    }

    public DashboardResponse getDashboard()
    {
        long totalPatients = patientRepository.count();

        long totalWorkflowCases = repository.count();

        long pendingCases = repository.countByStatus(GlobalEnums.WorkflowStatus.REGISTERED);

        long completedCases = repository.countByStatus(GlobalEnums.WorkflowStatus.COMPLETED);

//        List<WorkflowCaseResponse> recentWorkflows = repository
//                .findTop5ByOrderByCreatedAtDesc()
//                .stream()
//                .map(this::mapToResponse)
//                .toList();

        List<WorkflowCaseTaskResponse> todayTasks = repository
                .findTop5ByOrderByUpdatedAtDesc()
                .stream()
                .map(this::mapToTask)
                .toList();

        return DashboardResponse.builder()
                .totalPatients(totalPatients)
                .totalWorkflowCases(totalWorkflowCases)
                .pendingCases(pendingCases)
                .completedCases(completedCases)
//                .recentWorkflows(recentWorkflows)
                .todayTasks(todayTasks)
                .build();
    }

    @Override
    public WorkflowCaseDashboardResponse getDashboard(String department)
    {

        List<WorkflowCase> cases = repository.findByCurrentDepartment(department);

        return WorkflowCaseDashboardResponse.builder()
                .totalCases((long) cases.size())
                .pendingCases(cases.stream().filter(c -> c.getStatus() != null).count())
                .completedCases(0L)
                .myAssignedCases((long) cases.size())
                .build();

    }

    @Override
    public WorkflowCaseResponse performAction(Long caseId,
                                              WorkflowCaseActionRequest request)
    {

        WorkflowCase wc = repository.findById(caseId)
                .orElseThrow(() -> new RuntimeException("Case not found"));

        String oldDepartment = wc.getCurrentDepartment();

        String oldStatus = wc.getStatus().name();

        saveHistory(wc, String.valueOf(request.getAction()), oldDepartment, wc.getCurrentDepartment(), oldStatus, wc.getStatus().name(), request.getRemarks(), 1L);

        switch (request.getAction().toString()) {

            case "REFER_TO_OT" -> {
                wc.setCurrentDepartment("OT");
                wc.setStatus(com.artem.workflow.constants.GlobalEnums.WorkflowStatus.REFERRED_FOR_ASSESSMENT);
            }

            case "CONTINUE_WITHOUT_OT" -> {
                wc.setCurrentDepartment("BILLING");
                wc.setStatus(com.artem.workflow.constants.GlobalEnums.WorkflowStatus.READY_FOR_BILLING);
            }

            case "SUBMIT_ASSESSMENT" -> {
                wc.setCurrentDepartment("OPD");
                wc.setStatus(com.artem.workflow.constants.GlobalEnums.WorkflowStatus.ASSESSMENT_COMPLETED);
            }

            case "APPROVE_ASSESSMENT" -> {
                wc.setCurrentDepartment("MRD");
                wc.setStatus(com.artem.workflow.constants.GlobalEnums.WorkflowStatus.APPROVED);
            }

            case "REJECT_ASSESSMENT" -> {
                wc.setCurrentDepartment("OT");
                wc.setStatus(com.artem.workflow.constants.GlobalEnums.WorkflowStatus.REASSESSMENT_REQUIRED);
            }

            case "APPROVE_REPORT" -> {
                wc.setCurrentDepartment("MRD");
                wc.setStatus(com.artem.workflow.constants.GlobalEnums.WorkflowStatus.REPORT_APPROVED);
            }

            case "REJECT_REPORT" -> {
                wc.setCurrentDepartment("OPD");
                wc.setStatus(com.artem.workflow.constants.GlobalEnums.WorkflowStatus.REPORT_CORRECTION_REQUIRED);
            }

        }

        wc.setRemarks(request.getRemarks());
        wc.setUpdatedAt(LocalDateTime.now());

        wc = repository.save(wc);

        return mapToResponse(wc);

    }

    @Override
    public List<WorkflowHistoryResponse> getHistory(Long caseId)
    {
        return workflowHistoryRepository
                .findByWorkflowCaseIdOrderByPerformedAtAsc(caseId)
                .stream()
                .map(history -> WorkflowHistoryResponse.builder()
                        .action(history.getAction())
                        .fromDepartment(history.getFromDepartment())
                        .toDepartment(history.getToDepartment())
                        .previousStatus(history.getPreviousStatus())
                        .currentStatus(history.getCurrentStatus())
                        .remarks(history.getRemarks())
                        .performedBy(history.getPerformedBy())
                        .performedAt(history.getPerformedAt())
                        .build())
                .toList();
    }

    @Override
    public void saveHistory(WorkflowCase workflowCase, String action, String fromDepartment, String toDepartment, String previousStatus, String currentStatus, String remarks, Long performedBy)
    {

        WorkflowHistory history = new WorkflowHistory();

        history.setWorkflowCaseId(workflowCase.getId());
        history.setAction(action);
        history.setFromDepartment(fromDepartment);
        history.setToDepartment(toDepartment);
        history.setPreviousStatus(previousStatus);
        history.setCurrentStatus(currentStatus);
        history.setRemarks(remarks);
        history.setPerformedBy(performedBy);
        history.setPerformedAt(LocalDateTime.now());

        workflowHistoryRepository.save(history);

    }

    private String generateCaseNumber()
    {
        return "CASE" + System.currentTimeMillis();
    }

    public BillingResponse generateBill(Long workflowId,
                                        CreateBillingRequest request)
    {

        WorkflowCase workflowCase = repository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow Case not found"));

        WorkflowBilling billing = new WorkflowBilling();

        billing.setWorkflowCase(workflowCase);

        billing.setConsultationFee(request.getConsultationFee());
        billing.setMedicineFee(request.getMedicineFee());
        billing.setLabFee(request.getLabFee());
        billing.setOtherCharges(request.getOtherCharges());

        double total =
                request.getConsultationFee()
                        + request.getMedicineFee()
                        + request.getLabFee()
                        + request.getOtherCharges();

        billing.setTotalAmount(total);

        billing.setPaymentStatus(
                GlobalEnums.PaymentStatus.valueOf(request.getPaymentStatus()));

        billing.setBilledAt(LocalDateTime.now());

        billing = workflowBillingRepository.save(billing);

        return mapToBillingResponse(billing);

    }

    public BillingResponse getBill(Long workflowId)
    {

        WorkflowCase workflowCase = repository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow Case not found"));

        WorkflowBilling billing = workflowBillingRepository
                .findByWorkflowCase(workflowCase)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        return mapToBillingResponse(billing);

    }

    public WorkflowCaseResponse completeWorkflow(Long workflowId)
    {

        WorkflowCase workflowCase = repository.findById(workflowId).orElseThrow(() -> new RuntimeException("Workflow Case not found"));

        workflowCase.setStatus(GlobalEnums.WorkflowStatus.COMPLETED);

        workflowCase.setCurrentDepartment("COMPLETED");

        workflowCase.setUpdatedAt(LocalDateTime.now());

        workflowCase = repository.save(workflowCase);

        return mapToResponse(workflowCase);

    }

    private BillingResponse mapToBillingResponse(WorkflowBilling billing)
    {

        WorkflowCase workflowCase = billing.getWorkflowCase();

        return BillingResponse.builder()
                .id(billing.getId())
                .workflowCaseId(workflowCase.getId())
                .caseNumber(workflowCase.getCaseNumber())
                .patientNumber(workflowCase.getPatient().getPatientNumber())
                .patientName(
                        workflowCase.getPatient().getFirstName()
                                + " "
                                + workflowCase.getPatient().getLastName())
                .consultationFee(billing.getConsultationFee())
                .medicineFee(billing.getMedicineFee())
                .labFee(billing.getLabFee())
                .otherCharges(billing.getOtherCharges())
                .totalAmount(billing.getTotalAmount())
                .paymentStatus(billing.getPaymentStatus().name())
                .billedAt(billing.getBilledAt())
                .build();

    }

    private WorkflowCaseResponse mapToResponse(WorkflowCase workflowCase)
    {
        return WorkflowCaseResponse.builder()
                .id(workflowCase.getId())
                .patientId(workflowCase.getPatient().getId())
                .patientNumber(workflowCase.getPatient().getPatientNumber())
                .patientName(workflowCase.getPatient().getFirstName() + " " + workflowCase.getPatient().getLastName())
                .assignedDoctor(workflowCase.getAssignedDoctor().getUsername())
                .assignedDepartment(workflowCase.getAssignedDoctor().getDepartment().getName())
                .status(workflowCase.getStatus().name())
                .build();
    }

    private WorkflowCaseTaskResponse mapToTask(WorkflowCase workflowCase)
    {

        return WorkflowCaseTaskResponse.builder()
                .caseId(workflowCase.getId())
                .caseNumber(workflowCase.getCaseNumber())
                .patientNumber(workflowCase.getPatient().getPatientNumber())
                .patientName(workflowCase.getPatient().getFirstName() + " " + workflowCase.getPatient().getLastName())
                .priority(workflowCase.getPriority())
                .status(workflowCase.getStatus().name())
                .assignedDoctor(workflowCase.getAssignedDoctor().getUsername())
                .currentDepartment(workflowCase.getCurrentDepartment())
                .assignedDate(workflowCase.getCreatedAt())
                .build();
    }
}