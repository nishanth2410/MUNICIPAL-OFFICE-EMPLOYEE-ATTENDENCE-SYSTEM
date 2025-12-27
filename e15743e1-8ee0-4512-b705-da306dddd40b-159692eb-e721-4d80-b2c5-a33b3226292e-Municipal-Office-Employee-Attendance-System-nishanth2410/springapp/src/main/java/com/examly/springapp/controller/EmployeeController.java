package com.examly.springapp.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepository repo;
    
    @PutMapping("/{id}")
    public ResponseEntity<Employee> addEmployee(@PathVariable int id,@RequestBody Employee employee){
        Employee existing = repo.findById(id).orElse(null);
        if(existing == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        }
        existing.setDepartment(employee.getDepartment());
        existing.setEmail(employee.getEmail());
        existing.setEmpCode(employee.getEmpCode());
        existing.setName(employee.getName());
        repo.save(existing);
        return new ResponseEntity<>(existing,HttpStatus.OK);

    }

    @GetMapping
    public List<Employee> getAllEmployee(){
        return repo.findAll();
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id){
        Employee employee = repo.findById(id).orElse(null);
        if(employee == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return new ResponseEntity<>(employee,HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee){
        try{
            repo.save(employee);
            return new ResponseEntity<>(employee,HttpStatus.OK);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        
        }
    }
}
