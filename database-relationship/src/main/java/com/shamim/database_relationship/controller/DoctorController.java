package com.shamim.database_relationship.controller;

import com.shamim.database_relationship.dto.request.AssignDoctorsToDepartmentRequestDto;
import com.shamim.database_relationship.dto.request.DoctorRequestDto;
import com.shamim.database_relationship.dto.response.DoctorResponseDto;
import com.shamim.database_relationship.service.DoctorService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/doctor")
public class DoctorController {
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping("/assignDoctorsToDepartment")
    public ResponseEntity<String> assignDoctorsToDepartment(
            @RequestBody AssignDoctorsToDepartmentRequestDto dto) {
        doctorService.assignDoctorsToDepartment(dto.getDepartmentId(), dto.getDoctorIds());
        return ResponseEntity.ok("Doctors assigned to department successfully.");
    }

    @PostMapping
    public ResponseEntity<DoctorResponseDto> createDoctor(@RequestBody DoctorRequestDto dto) {
        return ResponseEntity.ok(doctorService.createDoctor(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> getDoctorById(@PathVariable long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @GetMapping
    public ResponseEntity<Page<DoctorResponseDto>> getAllDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        Page<DoctorResponseDto> result = doctorService.getAllDoctors(page, size, sortBy, sortDir);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> updateDoctor(@PathVariable long id, @RequestBody DoctorRequestDto dto) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}

