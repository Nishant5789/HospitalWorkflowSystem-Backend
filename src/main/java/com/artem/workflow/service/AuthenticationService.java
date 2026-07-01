package com.artem.workflow.service;

import com.artem.workflow.dto.LoginRequest;
import com.artem.workflow.dto.LoginResponse;
import com.artem.workflow.dto.RegisterRequest;
import com.artem.workflow.entity.Department;
import com.artem.workflow.entity.Role;
import com.artem.workflow.entity.User;
import com.artem.workflow.repository.DepartmentRepository;
import com.artem.workflow.repository.RoleRepository;
import com.artem.workflow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService
{

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final DepartmentRepository departmentRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public void register(RegisterRequest request)
    {

        if (userRepository.existsByUsername(request.getUsername()))
        {
            throw new RuntimeException("Username already exists.");
        }

        if (userRepository.existsByEmail(request.getEmail()))
        {
            throw new RuntimeException("Email already exists.");
        }

        Role role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Role not found."));

        Department department = departmentRepository.findByName(request.getDepartment())
                .orElseThrow(() -> new RuntimeException("Department not found."));

        User user = new User();

        user.setUsername(request.getUsername());

        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(role);

        user.setDepartment(department);

        userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request)
    {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found."));

        return LoginResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().getName())
                .department(user.getDepartment().getName())
                .message("Login successful.")
                .build();
    }

}
