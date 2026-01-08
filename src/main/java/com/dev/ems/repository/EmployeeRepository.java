package com.dev.ems.repository;

import com.dev.ems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Custom query methods can be added here if needed
    // Example: List<Employee> findByDepartment(String dept);
}
