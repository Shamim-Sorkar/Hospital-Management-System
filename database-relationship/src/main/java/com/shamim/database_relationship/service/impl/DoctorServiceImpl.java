package com.shamim.database_relationship.service.impl;

import com.shamim.database_relationship.dto.request.DoctorRequestDto;
import com.shamim.database_relationship.dto.response.DoctorResponseDto;
import com.shamim.database_relationship.entity.Department;
import com.shamim.database_relationship.entity.Doctor;
import com.shamim.database_relationship.mapper.DoctorMapper;
import com.shamim.database_relationship.repository.DepartmentRepository;
import com.shamim.database_relationship.repository.DoctorRepository;
import com.shamim.database_relationship.service.DoctorService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository,
                             DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public void assignDoctorsToDepartment(long departmentId, Set<Long> doctorIds) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        for (Long doctorId : doctorIds) {
            Doctor doctor = doctorRepository.findById(doctorId)
                    .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + doctorId));

            department.getDoctors().add(doctor);
            doctor.getDepartments().add(department);
        }

        departmentRepository.save(department);
    }

    @Override
    public DoctorResponseDto createDoctor(DoctorRequestDto dto) {
        List<Department> departmentList = departmentRepository.findAllById(dto.getDepartmentIds());
        Set<Department> departments = new HashSet<>(departmentList);

        Doctor doctor = new Doctor();
        DoctorMapper.updateDoctor(doctor, dto, departments);

        Doctor savedDoctor = doctorRepository.save(doctor);
        return DoctorMapper.toResponseDto(savedDoctor);
    }

    @Override
    public DoctorResponseDto getDoctorById(long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with ID: " + id));
        return DoctorMapper.toResponseDto(doctor);
    }

    @Override
    public Page<DoctorResponseDto> getAllDoctors(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Doctor> doctorPage = doctorRepository.findAll(pageable);

        List<DoctorResponseDto> dtoList = new ArrayList<>();
        for (Doctor doctor : doctorPage.getContent()) {
            dtoList.add(DoctorMapper.toResponseDto(doctor));
        }

        return new PageImpl<>(dtoList, pageable, doctorPage.getTotalElements());
    }

    @Override
    public DoctorResponseDto updateDoctor(long id, DoctorRequestDto dto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with ID: " + id));

        List<Department> departmentList = departmentRepository.findAllById(dto.getDepartmentIds());
        Set<Department> departments = new HashSet<>(departmentList);

        DoctorMapper.updateDoctor(doctor, dto, departments);

        Doctor updated = doctorRepository.save(doctor);
        return DoctorMapper.toResponseDto(updated);
    }

    @Override
    public void deleteDoctor(long id) {
        if (!doctorRepository.existsById(id)) {
            throw new EntityNotFoundException("Doctor not found with ID: " + id);
        }
        doctorRepository.deleteById(id);
    }
}


