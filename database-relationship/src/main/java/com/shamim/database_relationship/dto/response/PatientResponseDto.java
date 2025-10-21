package com.shamim.database_relationship.dto.response;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PatientResponseDto {
    private long id;
    private String name;
    private String gender;
    private String mobileNumber;
    private String email;

    private InsuranceResponseDto insurance;

    private List<AppointmentResponseDto> appointments;
}
