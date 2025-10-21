package com.shamim.database_relationship.service;

import com.shamim.database_relationship.dto.request.DepartmentRequestDto;
import com.shamim.database_relationship.dto.response.DepartmentResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DepartmentService {
    DepartmentResponseDto createDepartment(DepartmentRequestDto dto);
    DepartmentResponseDto getDepartmentById(long id);
    Page<DepartmentResponseDto> getAllDepartments(Pageable pageable);
    DepartmentResponseDto updateDepartment(long id, DepartmentRequestDto dto);
    void deleteDepartment(long id);
}

