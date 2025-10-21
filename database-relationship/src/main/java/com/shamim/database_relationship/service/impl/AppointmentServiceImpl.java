package com.shamim.database_relationship.service.impl;

import com.shamim.database_relationship.dto.request.AppointmentRequestDto;
import com.shamim.database_relationship.dto.response.AppointmentResponseDto;
import com.shamim.database_relationship.entity.Appointment;
import com.shamim.database_relationship.entity.Patient;
import com.shamim.database_relationship.mapper.AppointmentMapper;
import com.shamim.database_relationship.repository.AppointmentRepository;
import com.shamim.database_relationship.repository.PatientRepository;
import com.shamim.database_relationship.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    @Autowired
    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public AppointmentResponseDto createAppointmentForPatient(AppointmentRequestDto dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + dto.getPatientId()));

        Appointment appointment = Appointment.builder()
                .appointmentDateTime(dto.getAppointmentDateTime())
                .appointmentReason(dto.getAppointmentReason())
                .patient(patient)
                .build();

        Appointment savedAppointment = appointmentRepository.save(appointment);
        return AppointmentMapper.toAppointmentResponseDto(savedAppointment);
    }

    @Override
    public AppointmentResponseDto updateAppointmentForPatient(AppointmentRequestDto dto, long appointmentId) {
        Patient updatedPatient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + dto.getPatientId()));

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + appointmentId));

        Appointment updatedAppointment = AppointmentMapper.toUpdatedAppointment(dto, appointment, updatedPatient);
        appointmentRepository.save(updatedAppointment);
        return AppointmentMapper.toAppointmentResponseDto(updatedAppointment);
    }
}
