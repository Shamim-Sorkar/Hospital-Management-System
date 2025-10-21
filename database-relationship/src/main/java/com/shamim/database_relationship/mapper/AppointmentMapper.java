package com.shamim.database_relationship.mapper;

import com.shamim.database_relationship.dto.request.AppointmentRequestDto;
import com.shamim.database_relationship.dto.response.AppointmentResponseDto;
import com.shamim.database_relationship.entity.Appointment;
import com.shamim.database_relationship.entity.Patient;

import java.util.ArrayList;
import java.util.List;

public class AppointmentMapper {
    private AppointmentMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    public static AppointmentResponseDto toAppointmentResponseDto(Appointment appointment) {
        if (appointment == null) return null;

        return AppointmentResponseDto.builder()
                .id(appointment.getId())
                .appointmentDateTime(appointment.getAppointmentDateTime())
                .appointmentReason(appointment.getAppointmentReason())
                .patientId(appointment.getPatient() != null ? appointment.getPatient().getId()  : 0)
                .build();
    }

    public static List<AppointmentResponseDto> toAppointmentResponseDtoList(List<Appointment> appointments) {
        List<AppointmentResponseDto> appointmentDtos = new ArrayList<>();
        if (appointments != null) {
            for (Appointment app : appointments) {
                appointmentDtos.add(toAppointmentResponseDto(app));
            }
        }
        return appointmentDtos;
    }

    public static Appointment toUpdatedAppointment(AppointmentRequestDto dto, Appointment appointment, Patient patient) {
        if (dto == null) return null;

        appointment.setAppointmentReason(dto.getAppointmentReason());
        appointment.setAppointmentDateTime(dto.getAppointmentDateTime());
        appointment.setPatient(patient);
        return appointment;
    }
}
