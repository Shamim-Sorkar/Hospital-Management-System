package com.shamim.database_relationship.service;

import com.shamim.database_relationship.dto.request.DoctorRequestDto;
import com.shamim.database_relationship.dto.response.DoctorResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Set;

public interface DoctorService {
    void assignDoctorsToDepartment(long departmentId, Set<Long> doctorIds);
    DoctorResponseDto createDoctor(DoctorRequestDto dto);
    DoctorResponseDto getDoctorById(long id);
    Page<DoctorResponseDto> getAllDoctors(int page, int size, String sortBy, String sortDir);
    DoctorResponseDto updateDoctor(long id, DoctorRequestDto dto);
    void deleteDoctor(long id);
}
