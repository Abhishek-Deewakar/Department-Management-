package com.example.departmentcrud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    // Custom query methods can be added here
    // Spring Data JPA automatically implements basic CRUD operations
}