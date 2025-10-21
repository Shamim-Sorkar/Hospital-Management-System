package com.shamim.database_relationship.mapper;

import com.shamim.database_relationship.dto.request.PatientRequestDto;
import com.shamim.database_relationship.dto.response.AppointmentResponseDto;
import com.shamim.database_relationship.dto.response.InsuranceResponseDto;
import com.shamim.database_relationship.dto.response.PatientResponseDto;
import com.shamim.database_relationship.entity.Appointment;
import com.shamim.database_relationship.entity.Insurance;
import com.shamim.database_relationship.entity.Patient;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.shamim.database_relationship.mapper.AppointmentMapper.toAppointmentResponseDtoList;

@Component
public class PatientMapper {
    private PatientMapper() {}

    public static Patient toPatient(PatientRequestDto dto) {
        return Patient.builder()
                .name(dto.getName())
                .gender(dto.getGender())
                .mobileNumber(dto.getMobileNumber())
                .email(dto.getEmail())
                .build();
    }

    public static PatientResponseDto toPatientResponseDto(Patient patient) {
        if (patient == null) return null;

        InsuranceResponseDto insuranceResponseDto = InsuranceMapper.toInsuranceResponseDto(patient.getInsurance());
        List<AppointmentResponseDto> appointmentResponseDtos = toAppointmentResponseDtoList(patient.getAppointments());

        return PatientResponseDto.builder()
                .id(patient.getId())
                .name(patient.getName())
                .gender(patient.getGender())
                .mobileNumber(patient.getMobileNumber())
                .email(patient.getEmail())
                .appointments(appointmentResponseDtos)
                .insurance(insuranceResponseDto)
                .build();
    }
}
