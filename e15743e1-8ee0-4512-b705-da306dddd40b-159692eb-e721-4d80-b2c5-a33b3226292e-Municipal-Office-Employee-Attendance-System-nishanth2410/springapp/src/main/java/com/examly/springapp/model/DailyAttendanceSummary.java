package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class DailyAttendanceSummary {
    @Id
    private int id;
    private String employeeCode;
    private String date;

    public void setEmployeeCode(String employeeCode){
        this.employeeCode=employeeCode;
    }

    public String getEmployeeCode(){
        return employeeCode;
    }

    public void setDate(String date){
        this.date=date;
    }

    public String getDate(){
        return date;
    }
    
}
