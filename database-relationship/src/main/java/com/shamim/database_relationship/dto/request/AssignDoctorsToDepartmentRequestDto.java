package com.shamim.database_relationship.dto.request;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssignDoctorsToDepartmentRequestDto {
    private long departmentId;
    private Set<Long> doctorIds;
}


