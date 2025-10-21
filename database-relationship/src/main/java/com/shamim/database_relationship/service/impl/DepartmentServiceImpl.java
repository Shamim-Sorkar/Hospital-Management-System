package com.shamim.database_relationship.service.impl;

import com.shamim.database_relationship.dto.request.DepartmentRequestDto;
import com.shamim.database_relationship.dto.response.DepartmentResponseDto;
import com.shamim.database_relationship.entity.Department;
import com.shamim.database_relationship.mapper.DepartmentMapper;
import com.shamim.database_relationship.repository.DepartmentRepository;
import com.shamim.database_relationship.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private DepartmentRepository departmentRepository;

    @Autowired
    DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto dto) {
        Department department = DepartmentMapper.toDepartment(dto);
        Department saved = departmentRepository.save(department);
        return DepartmentMapper.toResponseDto(saved);
    }

    @Override
    public DepartmentResponseDto getDepartmentById(long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        return DepartmentMapper.toResponseDto(department);
    }

    @Override
    public Page<DepartmentResponseDto> getAllDepartments(Pageable pageable) {
        Page<Department> departments = departmentRepository.findAll(pageable);
        return departments.map(DepartmentMapper::toResponseDto);
    }

    @Override
    public DepartmentResponseDto updateDepartment(long id, DepartmentRequestDto dto) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        DepartmentMapper.updateDepartment(department, dto);
        Department updated = departmentRepository.save(department);
        return DepartmentMapper.toResponseDto(updated);
    }

    @Override
    public void deleteDepartment(long id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Department not found");
        }
        departmentRepository.deleteById(id);
    }
}

