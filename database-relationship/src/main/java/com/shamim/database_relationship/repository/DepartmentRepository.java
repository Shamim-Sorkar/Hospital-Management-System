package com.shamim.database_relationship.repository;

import com.shamim.database_relationship.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
