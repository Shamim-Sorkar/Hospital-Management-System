package com.shamim.database_relationship.service;

import com.shamim.database_relationship.dto.request.PatientRequestDto;
import com.shamim.database_relationship.dto.response.PatientResponseDto;
import org.springframework.data.domain.Page;

public interface PatientService {
    PatientResponseDto createPatient(PatientRequestDto patientResponseDto);

    Page<PatientResponseDto> getAllPatients(int page, int size, String sortBy, String sortDir);

    PatientResponseDto getPatientById(long id);

    PatientResponseDto updatePatient(long id, PatientRequestDto dto);

    void deletePatient(long id);
}
