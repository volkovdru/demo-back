package ru.volkovd.demo.attendance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import ru.volkovd.demo.employee.model.Employee;
import ru.volkovd.demo.shift.model.Shift;

@Entity
@Table(name = "attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Дата обязательна для заполнения")
    @Column(name = "date", nullable = false)
    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shift_id")
    private Shift shift;

    @Column(name = "is_absent")
    private Boolean isAbsent = false;

    @Column(name = "notes")
    private String notes;

    public Attendance() {}

        public Attendance(LocalDate date, Employee employee, Shift shift) {
        this.date = date;
        this.employee = employee;
        this.shift = shift;
    }

    public Attendance(LocalDate date, Employee employee, Shift shift, Boolean isAbsent, String notes) {
        this.date = date;
        this.employee = employee;
        this.shift = shift;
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

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Shift getShift() {
        return shift;
    }

    public void setShift(Shift shift) {
        this.shift = shift;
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
        return "Attendance{" +
                "id=" + id +
                ", date=" + date +
                ", employee=" + (employee != null ? employee.getId() : null) +
                ", shift=" + (shift != null ? shift.getId() : null) +
                ", isAbsent=" + isAbsent +
                ", notes='" + notes + '\'' +
                '}';
    }
} 