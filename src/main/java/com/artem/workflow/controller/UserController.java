package com.artem.workflow.controller;

import com.artem.workflow.dto.UserResponse;
import com.artem.workflow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController
{
    private final UserRepository userRepository;

    @GetMapping("/doctors")
    public List<UserResponse> getDoctors()
    {
        return userRepository.findByRole_Name("DOCTOR")
                .stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getUsername()))
                .toList();
    }
}