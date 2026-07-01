package com.artem.workflow.service;


import com.artem.workflow.dto.CreatePatientRequest;
import com.artem.workflow.dto.PatientResponse;
import com.artem.workflow.dto.UpdatePatientRequest;

import java.util.List;

public interface PatientService
{
    PatientResponse create(CreatePatientRequest request);

    List<PatientResponse> findAll();

    PatientResponse findById(Long id);

    PatientResponse update(Long id, UpdatePatientRequest request);

    void delete(Long id);
}
