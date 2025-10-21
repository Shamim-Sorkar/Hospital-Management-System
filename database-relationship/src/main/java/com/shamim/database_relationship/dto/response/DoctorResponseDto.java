package com.shamim.database_relationship.dto.response;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorResponseDto {
    private long id;
    private String name;
    private String specialisation;
    private String email;
    private Set<String> departments;
}

