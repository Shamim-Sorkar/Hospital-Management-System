package com.shamim.database_relationship.repository;

import com.shamim.database_relationship.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}

