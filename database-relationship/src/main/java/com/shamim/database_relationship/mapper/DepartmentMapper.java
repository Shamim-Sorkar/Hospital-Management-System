package com.shamim.database_relationship.mapper;

import com.shamim.database_relationship.dto.request.DepartmentRequestDto;
import com.shamim.database_relationship.dto.response.DepartmentResponseDto;
import com.shamim.database_relationship.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {
    public static DepartmentResponseDto toResponseDto(Department department) {
        DepartmentResponseDto dto = new DepartmentResponseDto();
        dto.setId(department.getId());
        dto.setName(department.getName());
        return dto;
    }

    public static Department toDepartment(DepartmentRequestDto dto) {
        Department department = new Department();
        department.setName(dto.getName());
        return department;
    }

    public static void updateDepartment(Department department, DepartmentRequestDto dto) {
        department.setName(dto.getName());
    }
}

