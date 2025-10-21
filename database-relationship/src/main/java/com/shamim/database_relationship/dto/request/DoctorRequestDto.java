package com.shamim.database_relationship.dto.request;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorRequestDto {
    private String name;
    private String specialisation;
    private String email;
    private Set<Long> departmentIds;
}
