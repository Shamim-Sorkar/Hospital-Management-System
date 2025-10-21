package com.shamim.database_relationship.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsuranceResponseDto {
    private long id;
    private String insuranceProvider;
    private LocalDate validUntil;
    private String insuranceNumber;
    private long patientId;
}
