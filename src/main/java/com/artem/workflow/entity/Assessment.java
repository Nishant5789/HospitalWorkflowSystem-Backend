package com.artem.workflow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "assessments")
@Getter
@Setter
public class Assessment
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_case_id", nullable = false, unique = true)
    private WorkflowCase workflowCase;

    @Column(columnDefinition = "TEXT")
    private String assessmentNotes;

    @Column(columnDefinition = "TEXT")
    private String diagnosis;

    @Column(columnDefinition = "TEXT")
    private String recommendedTreatment;

    @Enumerated(EnumType.STRING)
    private AssessmentStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assessed_by")
    private User assessedBy;

    private LocalDateTime assessedAt;

    @PrePersist
    public void prePersist()
    {
        assessedAt = LocalDateTime.now();
    }

    public enum AssessmentStatus
    {
        DRAFT,
        SUBMITTED
    }

}
