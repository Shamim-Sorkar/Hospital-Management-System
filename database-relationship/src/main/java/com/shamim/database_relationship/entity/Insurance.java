package com.shamim.database_relationship.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "INSURANCE")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Insurance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String insuranceProvider;
    private LocalDate validUntil;
    private String insuranceNumber;

    @OneToOne(mappedBy = "insurance")
    private Patient patient;
}
