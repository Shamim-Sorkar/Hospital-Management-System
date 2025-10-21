package com.shamim.database_relationship.controller;

import com.shamim.database_relationship.dto.request.AppointmentRequestDto;
import com.shamim.database_relationship.dto.response.AppointmentResponseDto;
import com.shamim.database_relationship.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;

    @Autowired
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    public ResponseEntity<AppointmentResponseDto> createAppointmentForPatient(@RequestBody AppointmentRequestDto dto) {
        AppointmentResponseDto response = appointmentService.createAppointmentForPatient(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentResponseDto> updateAppointmentForPatient(@RequestBody AppointmentRequestDto dto, @PathVariable long id) {
        AppointmentResponseDto updatedAppointment = appointmentService.updateAppointmentForPatient(dto, id);
        return ResponseEntity.ok(updatedAppointment);
    }
}
