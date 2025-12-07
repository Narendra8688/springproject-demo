package com.example.wings.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.wings.Entities.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{


    
}