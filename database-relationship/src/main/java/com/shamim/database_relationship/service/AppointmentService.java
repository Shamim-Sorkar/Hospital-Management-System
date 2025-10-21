package com.shamim.database_relationship.service;

import com.shamim.database_relationship.dto.request.AppointmentRequestDto;
import com.shamim.database_relationship.dto.response.AppointmentResponseDto;

public interface AppointmentService {
    AppointmentResponseDto createAppointmentForPatient(AppointmentRequestDto dto);

    AppointmentResponseDto updateAppointmentForPatient(AppointmentRequestDto dto, long id);
}
