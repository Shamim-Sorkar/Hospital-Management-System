package com.shamim.database_relationship.service.impl;

import com.shamim.database_relationship.dto.request.PatientRequestDto;
import com.shamim.database_relationship.dto.response.PatientResponseDto;
import com.shamim.database_relationship.entity.Insurance;
import com.shamim.database_relationship.entity.Patient;
import com.shamim.database_relationship.mapper.PatientMapper;
import com.shamim.database_relationship.repository.InsuranceRepository;
import com.shamim.database_relationship.repository.PatientRepository;
import com.shamim.database_relationship.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;

    @Autowired
    public PatientServiceImpl(PatientRepository patientRepository, InsuranceRepository insuranceRepository) {
        this.patientRepository = patientRepository;
        this.insuranceRepository = insuranceRepository;
    }

    @Override
    public PatientResponseDto createPatient(PatientRequestDto dto) {
        Patient patient = PatientMapper.toPatient(dto);
        Patient savedPatient = patientRepository.save(patient);
        return PatientMapper.toPatientResponseDto(savedPatient);
    }

    @Override
    public Page<PatientResponseDto> getAllPatients(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Patient> patientPage = patientRepository.findAll(pageable);

        List<PatientResponseDto> dtoList = new ArrayList<>();
        for (Patient patient : patientPage.getContent()) {
            dtoList.add(PatientMapper.toPatientResponseDto(patient));
        }
        return new PageImpl<>(dtoList, pageable, patientPage.getTotalElements());
    }

    @Override
    public PatientResponseDto getPatientById(long id) {
        Patient patient = patientRepository.findById(id).orElse(null);
        return PatientMapper.toPatientResponseDto(patient);
    }

    @Override
    public PatientResponseDto updatePatient(long id, PatientRequestDto dto) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

        patient.setName(dto.getName());
        patient.setGender(dto.getGender());
        patient.setMobileNumber(dto.getMobileNumber());
        patient.setEmail(dto.getEmail());

        if (dto.getInsuranceId() != 0) {
            Insurance insurance = insuranceRepository.findById(dto.getInsuranceId())
                    .orElseThrow(() -> new RuntimeException("Insurance not found with id: " + dto.getInsuranceId()));
            patient.setInsurance(insurance);
        }

        Patient updatedPatient = patientRepository.save(patient);

        return PatientMapper.toPatientResponseDto(updatedPatient);
    }

    @Override
    public void deletePatient(long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

        patientRepository.delete(patient);
    }
}
