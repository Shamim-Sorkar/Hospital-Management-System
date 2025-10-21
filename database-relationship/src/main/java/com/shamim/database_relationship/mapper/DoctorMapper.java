package com.shamim.database_relationship.mapper;

import com.shamim.database_relationship.dto.request.DoctorRequestDto;
import com.shamim.database_relationship.dto.response.DoctorResponseDto;
import com.shamim.database_relationship.entity.Department;
import com.shamim.database_relationship.entity.Doctor;

import java.util.HashSet;
import java.util.Set;

public class DoctorMapper {
    private DoctorMapper() {}

    public static DoctorResponseDto toResponseDto(Doctor doctor) {
        DoctorResponseDto dto = new DoctorResponseDto();
        dto.setId(doctor.getId());
        dto.setName(doctor.getName());
        dto.setSpecialisation(doctor.getSpecialisation());
        dto.setEmail(doctor.getEmail());

        Set<String> departmentNames = new HashSet<>();
        for (Department department : doctor.getDepartments()) {
            if (department != null && department.getName() != null) {
                departmentNames.add(department.getName());
            }
        }
        dto.setDepartments(departmentNames);

        return dto;
    }

    public static void updateDoctor(Doctor doctor, DoctorRequestDto dto, Set<Department> departments) {
        doctor.setName(dto.getName());
        doctor.setSpecialisation(dto.getSpecialisation());
        doctor.setEmail(dto.getEmail());
        doctor.setDepartments(departments);
    }
}

