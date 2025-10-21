package com.shamim.database_relationship.repository;

import com.shamim.database_relationship.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
}
