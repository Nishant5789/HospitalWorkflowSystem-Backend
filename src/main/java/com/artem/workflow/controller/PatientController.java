package com.artem.workflow.controller;

import com.artem.workflow.dto.CreatePatientRequest;
import com.artem.workflow.dto.PatientResponse;
import com.artem.workflow.dto.UpdatePatientRequest;
import com.artem.workflow.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController
{

    private final PatientService patientService;

    @PostMapping
    public PatientResponse create(@Valid @RequestBody CreatePatientRequest request)
    {
        return patientService.create(request);
    }

    @GetMapping
    public List<PatientResponse> findAll()
    {
        return patientService.findAll();
    }

    @GetMapping("/{id}")
    public PatientResponse findById(@PathVariable Long id)
    {
        return patientService.findById(id);
    }

    @PutMapping("/{id}")
    public PatientResponse update(@PathVariable Long id, @RequestBody UpdatePatientRequest request)
    {
        return patientService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        patientService.delete(id);
    }

}