package ru.volkovd.demo.attendance.service;

import ru.volkovd.demo.attendance.dto.AttendanceDto;
import ru.volkovd.demo.attendance.model.Attendance;
import ru.volkovd.demo.employee.model.Employee;
import ru.volkovd.demo.shift.model.Shift;
import ru.volkovd.demo.attendance.repository.AttendanceRepository;
import ru.volkovd.demo.employee.repository.EmployeeRepository;
import ru.volkovd.demo.shift.repository.ShiftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AttendanceService {
    
    @Autowired
    private AttendanceRepository attendanceRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private ShiftRepository shiftRepository;
    
    public List<AttendanceDto> getAllAttendance() {
        return attendanceRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public AttendanceDto getAttendanceById(Long id) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Запись о посещаемости не найдена"));
        return convertToDto(attendance);
    }
    
    public AttendanceDto createAttendance(AttendanceDto attendanceDto) {
        Employee employee = employeeRepository.findById(attendanceDto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        
        Shift shift = null;
        if (attendanceDto.getShiftId() != null) {
            shift = shiftRepository.findById(attendanceDto.getShiftId())
                    .orElseThrow(() -> new RuntimeException("Смена не найдена"));
        }
        
        Attendance attendance = new Attendance(
                attendanceDto.getDate(),
                employee,
                shift,
                attendanceDto.getIsAbsent(),
                attendanceDto.getNotes()
        );
        
        Attendance savedAttendance = attendanceRepository.save(attendance);
        return convertToDto(savedAttendance);
    }
    
    public AttendanceDto updateAttendance(Long id, AttendanceDto attendanceDto) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Запись о посещаемости не найдена"));
        
        Employee employee = employeeRepository.findById(attendanceDto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        
        Shift shift = null;
        if (attendanceDto.getShiftId() != null) {
            shift = shiftRepository.findById(attendanceDto.getShiftId())
                    .orElseThrow(() -> new RuntimeException("Смена не найдена"));
        }
        
        attendance.setDate(attendanceDto.getDate());
        attendance.setEmployee(employee);
        attendance.setShift(shift);
        attendance.setIsAbsent(attendanceDto.getIsAbsent());
        attendance.setNotes(attendanceDto.getNotes());
        
        Attendance savedAttendance = attendanceRepository.save(attendance);
        return convertToDto(savedAttendance);
    }
    
    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }
    
    public List<AttendanceDto> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByDate(date).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<AttendanceDto> getAttendanceByEmployeeId(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<AttendanceDto> getAttendanceByEmployeeIdAndDateRange(Long employeeId, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, startDate, endDate).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<AttendanceDto> getAttendanceByDateRange(LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByDateBetween(startDate, endDate).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public AttendanceDto getAttendanceByEmployeeIdAndDate(Long employeeId, LocalDate date) {
        Attendance attendance = attendanceRepository.findByEmployeeIdAndDate(employeeId, date);
        return attendance != null ? convertToDto(attendance) : null;
    }
    
    private AttendanceDto convertToDto(Attendance attendance) {
        return new AttendanceDto(
                attendance.getId(),
                attendance.getDate(),
                attendance.getEmployee().getId(),
                attendance.getEmployee().getFirstName() + " " + attendance.getEmployee().getLastName(),
                attendance.getShift() != null ? attendance.getShift().getId() : null,
                attendance.getShift() != null ? attendance.getShift().getName() : null,
                attendance.getIsAbsent(),
                attendance.getNotes()
        );
    }
} 