package com.shamim.database_relationship.repository;

import com.shamim.database_relationship.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
