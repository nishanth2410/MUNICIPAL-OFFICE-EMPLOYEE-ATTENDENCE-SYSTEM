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

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.AttendanceLogRepository;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {
    @Autowired
    private AttendanceLogRepository repo;


    @GetMapping
    public List<AttendanceLog> getAllAttendanceLogs(){
        return repo.findAll();
    }


    @PutMapping("/{id}")
    public ResponseEntity<AttendanceLog> addAttendanceLog(@PathVariable int id,@RequestBody AttendanceLog attendanceLog){
        AttendanceLog existing = repo.findById(id).orElse(null);
        if(existing == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        }
        existing.setEmployeeCode(attendanceLog.getEmployeeCode());
        existing.setDate(attendanceLog.getDate());
        existing.setCheckOutTime(attendanceLog.getCheckOutTime());
        repo.save(existing);

        return new ResponseEntity<>(existing,HttpStatus.OK);

    }


    @PostMapping
    public ResponseEntity<AttendanceLog> addEmployee(@RequestBody AttendanceLog attendancelog){
        try{
            repo.save(attendancelog);
            return new ResponseEntity<>(attendancelog,HttpStatus.CREATED);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        
        }
    }

}

