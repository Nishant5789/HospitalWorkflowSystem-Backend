package com.artem.workflow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "workflow_history")
@Getter
@Setter
public class WorkflowHistory
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long workflowCaseId;

    private String action;

    private String fromDepartment;

    private String toDepartment;

    private String previousStatus;

    private String currentStatus;

    @Column(columnDefinition = "TEXT")
    private String remarks;

    private Long performedBy;

    private LocalDateTime performedAt;

}
