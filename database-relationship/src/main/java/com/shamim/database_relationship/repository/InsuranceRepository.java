package com.shamim.database_relationship.repository;

import com.shamim.database_relationship.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}

