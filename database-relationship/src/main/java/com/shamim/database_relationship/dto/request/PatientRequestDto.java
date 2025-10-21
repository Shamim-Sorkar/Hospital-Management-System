package com.shamim.database_relationship.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PatientRequestDto {
    private String name;
    private String gender;
    private String mobileNumber;
    private String email;
    private long insuranceId;
}
