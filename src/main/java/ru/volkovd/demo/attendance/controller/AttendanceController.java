package ru.volkovd.demo.attendance.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.volkovd.demo.attendance.service.AttendanceService;
import ru.volkovd.demo.attendance.dto.AttendanceDto;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {
    
    @Autowired
    private AttendanceService attendanceService;
    
    @GetMapping
    public ResponseEntity<List<AttendanceDto>> getAllAttendance() {
        List<AttendanceDto> attendance = attendanceService.getAllAttendance();
        return ResponseEntity.ok(attendance);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AttendanceDto> getAttendanceById(@PathVariable Long id) {
        try {
            AttendanceDto attendance = attendanceService.getAttendanceById(id);
            return ResponseEntity.ok(attendance);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<?> createAttendance(@Valid @RequestBody AttendanceDto attendanceDto) {
        try {
            AttendanceDto createdAttendance = attendanceService.createAttendance(attendanceDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdAttendance);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAttendance(@PathVariable Long id, @Valid @RequestBody AttendanceDto attendanceDto) {
        try {
            AttendanceDto updatedAttendance = attendanceService.updateAttendance(id, attendanceDto);
            return ResponseEntity.ok(updatedAttendance);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAttendance(@PathVariable Long id) {
        try {
            attendanceService.deleteAttendance(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/date/{date}")
    public ResponseEntity<List<AttendanceDto>> getAttendanceByDate(@PathVariable String date) {
        try {
            LocalDate localDate = LocalDate.parse(date);
            List<AttendanceDto> attendance = attendanceService.getAttendanceByDate(localDate);
            return ResponseEntity.ok(attendance);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<AttendanceDto>> getAttendanceByEmployeeId(@PathVariable Long employeeId) {
        List<AttendanceDto> attendance = attendanceService.getAttendanceByEmployeeId(employeeId);
        return ResponseEntity.ok(attendance);
    }
    
    @GetMapping("/employee/{employeeId}/range")
    public ResponseEntity<List<AttendanceDto>> getAttendanceByEmployeeIdAndDateRange(
            @PathVariable Long employeeId,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<AttendanceDto> attendance = attendanceService.getAttendanceByEmployeeIdAndDateRange(employeeId, start, end);
            return ResponseEntity.ok(attendance);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/range")
    public ResponseEntity<List<AttendanceDto>> getAttendanceByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<AttendanceDto> attendance = attendanceService.getAttendanceByDateRange(start, end);
            return ResponseEntity.ok(attendance);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/employee/{employeeId}/date/{date}")
    public ResponseEntity<AttendanceDto> getAttendanceByEmployeeIdAndDate(
            @PathVariable Long employeeId,
            @PathVariable String date) {
        try {
            LocalDate localDate = LocalDate.parse(date);
            AttendanceDto attendance = attendanceService.getAttendanceByEmployeeIdAndDate(employeeId, localDate);
            return attendance != null ? ResponseEntity.ok(attendance) : ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/debug")
    public ResponseEntity<String> logDebugInfo(@RequestBody String debugInfo) {
        System.out.println("=== DEBUG INFO ===");
        System.out.println(debugInfo);
        System.out.println("==================");
        return ResponseEntity.ok("Debug info logged");
    }
} 