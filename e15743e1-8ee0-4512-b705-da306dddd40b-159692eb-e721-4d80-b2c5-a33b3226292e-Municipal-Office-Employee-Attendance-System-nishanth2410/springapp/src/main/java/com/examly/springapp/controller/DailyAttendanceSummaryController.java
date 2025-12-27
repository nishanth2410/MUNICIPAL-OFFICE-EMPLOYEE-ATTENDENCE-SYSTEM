package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {
    @Autowired
    private DailyAttendanceSummaryRepository repo;
    @PostMapping("/create")
    public ResponseEntity<DailyAttendanceSummary> createAttendance(@RequestBody DailyAttendanceSummary dailyAttendanceSummary){
        repo.save(dailyAttendanceSummary);
        return ResponseEntity.ok(dailyAttendanceSummary);
    }

    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getWithPages(@RequestParam int page,@RequestParam int size){
        Pageable pageable = PageRequest.of(page,size);

        return repo.findAll(pageable);
    }

    @GetMapping("/employee/code/{empCode}")
    public Page<DailyAttendanceSummary> getWithCodePages(@PathVariable String empCode,@RequestParam int page,@RequestParam int size){
        Pageable pageable = PageRequest.of(page,size);

        return repo.findByEmployeeCode(empCode,pageable);
    }

}
