package com.shamim.database_relationship.dto.request;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AppointmentRequestDto {
    private LocalDateTime appointmentDateTime;
    private String appointmentReason;
    private long patientId;
}
