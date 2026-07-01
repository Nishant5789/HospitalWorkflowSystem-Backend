package com.artem.workflow.service;

import com.artem.workflow.dto.CreatePatientRequest;
import com.artem.workflow.dto.PatientResponse;
import com.artem.workflow.dto.UpdatePatientRequest;
import com.artem.workflow.entity.Patient;
import com.artem.workflow.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService
{

    private final PatientRepository patientRepository;

    @Override
    public PatientResponse create(CreatePatientRequest request)
    {

        Patient patient = new Patient();

        patient.setPatientNumber(generatePatientNumber());

        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setGender(request.getGender());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setMobileNumber(request.getMobileNumber());
        patient.setEmail(request.getEmail());
        patient.setBloodGroup(request.getBloodGroup());
        patient.setAddress(request.getAddress());

        patient = patientRepository.save(patient);

        return mapToResponse(patient);
    }

    @Override
    public List<PatientResponse> findAll()
    {

        return patientRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    @Override
    public PatientResponse findById(Long id)
    {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found."));

        return mapToResponse(patient);

    }

    @Override
    public PatientResponse update(Long id, UpdatePatientRequest request)
    {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found."));

        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setGender(request.getGender());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setMobileNumber(request.getMobileNumber());
        patient.setEmail(request.getEmail());
        patient.setBloodGroup(request.getBloodGroup());
        patient.setAddress(request.getAddress());

        patient = patientRepository.save(patient);

        return mapToResponse(patient);

    }

    @Override
    public void delete(Long id)
    {

        if (!patientRepository.existsById(id))
        {
            throw new RuntimeException("Patient not found.");
        }

        patientRepository.deleteById(id);

    }

    private String generatePatientNumber()
    {
        long nextId = patientRepository.count() + 1;

        return String.format("PAT%06d", nextId);
    }

    private PatientResponse mapToResponse(Patient patient)
    {
        return PatientResponse.builder()
                .id(patient.getId())
                .patientNumber(patient.getPatientNumber())
                .firstName(patient.getFirstName())
                .lastName(patient.getLastName())
                .gender(patient.getGender())
                .dateOfBirth(patient.getDateOfBirth())
                .mobileNumber(patient.getMobileNumber())
                .email(patient.getEmail())
                .bloodGroup(patient.getBloodGroup())
                .address(patient.getAddress())
                .build();
    }

}
