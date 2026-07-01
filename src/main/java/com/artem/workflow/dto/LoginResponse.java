package com.artem.workflow.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LoginResponse
{

    private Long id;

    private String username;

    private String email;

    private String role;

    private String department;

    private String message;

}
