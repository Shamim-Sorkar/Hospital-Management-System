package com.shamim.database_relationship.mapper;

import com.shamim.database_relationship.dto.response.InsuranceResponseDto;
import com.shamim.database_relationship.entity.Insurance;

public class InsuranceMapper {
    private InsuranceMapper() {}

    public static InsuranceResponseDto toInsuranceResponseDto(Insurance insurance) {
        if (insurance == null) return null;

        return InsuranceResponseDto.builder()
                .id(insurance.getId())
                .insuranceProvider(insurance.getInsuranceProvider())
                .validUntil(insurance.getValidUntil())
                .insuranceNumber(insurance.getInsuranceNumber())
                .patientId(insurance.getPatient() != null ? insurance.getPatient().getId() : 0)
                .build();
    }
}
