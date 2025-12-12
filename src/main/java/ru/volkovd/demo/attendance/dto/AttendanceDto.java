package ru.volkovd.demo.attendance.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class AttendanceDto {
    private Long id;
    
    @NotNull(message = "Дата обязательна для заполнения")
    private LocalDate date;
    
    @NotNull(message = "ID пользователя обязателен для заполнения")
    private Long employeeId;
    
    private String employeeName;
    
    private Long shiftId;
    
    private String shiftName;
    
    private Boolean isAbsent = false;
    
    private String notes;

    public AttendanceDto() {}

    public AttendanceDto(Long id, LocalDate date, Long employeeId, String employeeName, Long shiftId, String shiftName, Boolean isAbsent, String notes) {
        this.id = id;
        this.date = date;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.shiftId = shiftId;
        this.shiftName = shiftName;
        this.isAbsent = isAbsent;
        this.notes = notes;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Long getShiftId() {
        return shiftId;
    }

    public void setShiftId(Long shiftId) {
        this.shiftId = shiftId;
    }

    public String getShiftName() {
        return shiftName;
    }

    public void setShiftName(String shiftName) {
        this.shiftName = shiftName;
    }

    public Boolean getIsAbsent() {
        return isAbsent;
    }

    public void setIsAbsent(Boolean isAbsent) {
        this.isAbsent = isAbsent;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "AttendanceDto{" +
                "id=" + id +
                ", date=" + date +
                ", employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", shiftId=" + shiftId +
                ", shiftName='" + shiftName + '\'' +
                ", isAbsent=" + isAbsent +
                ", notes='" + notes + '\'' +
                '}';
    }
} 