package com.shamim.database_relationship.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AppointmentResponseDto {
    private long id;
    private LocalDateTime appointmentDateTime;
    private String appointmentReason;
    private long patientId;
}
