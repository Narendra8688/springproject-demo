package com.example.wings.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wings.Entities.Employee;
import com.example.wings.Repository.EmployeeRepository;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
 import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api")
public class EmpController {
    @Autowired
    private EmployeeRepository empr;

    @PostMapping("/CreateEmployee")
    public Employee postEmployee(@RequestBody Employee emp) {
        var e1 = empr.save(emp);
        return e1;
    }
    
    @GetMapping("/Employee")
    public List<Employee> getAllEmployee() {
        return empr.findAll();
    }

    @PutMapping("/UpdateEmployee/{id}")
    public String putMethodName(@PathVariable Long id, @RequestBody Employee emp) {
        try
        {
        var empById = empr.findById(id);
        var emp1 = empById.get();
        if(!empById.isEmpty()){
            emp1.setName(emp.getName());
            empr.save(emp1);
        }
        return "updated Employee successfully.";
    }
    catch(Exception e)
    {
        return "emp with specified id is not present.";
    }
    }

    @DeleteMapping("/DeleteEmployee/{id}")
    public String DeleteEmployeeById(@PathVariable Long id){
        var empById = empr.findById(id);
        if(empById.isEmpty()){
            return "No employee found";
        }
        empr.deleteById(id);
        return "successfully deleted.";
    }
}
