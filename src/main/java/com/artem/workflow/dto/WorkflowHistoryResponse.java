package com.artem.workflow.dto;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class WorkflowHistoryResponse
{

    private String action;

    private String fromDepartment;

    private String toDepartment;

    private String previousStatus;

    private String currentStatus;

    private String remarks;

    private Long performedBy;

    private LocalDateTime performedAt;

}
