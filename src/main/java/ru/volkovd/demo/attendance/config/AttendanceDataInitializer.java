package ru.volkovd.demo.attendance.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.volkovd.demo.attendance.model.Attendance;
import ru.volkovd.demo.attendance.repository.AttendanceRepository;
import ru.volkovd.demo.employee.model.Employee;
import ru.volkovd.demo.employee.repository.EmployeeRepository;
import ru.volkovd.demo.shift.model.Shift;
import ru.volkovd.demo.shift.repository.ShiftRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
@Order(4)
public class AttendanceDataInitializer implements ApplicationRunner {
    
    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final ShiftRepository shiftRepository;

    @Override
    public void run(ApplicationArguments args) {
        if (attendanceRepository.count() == 0) {
            log.info("Инициализация начальных данных для посещаемости...");
            
            // Получаем всех сотрудников и создаем карту по ID
            List<Employee> employees = employeeRepository.findAll();
            Map<Long, Employee> employeeMap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, e -> e));
            
            // Получаем все смены и создаем карту по имени и времени
            List<Shift> shifts = shiftRepository.findAll();
            Map<String, Shift> shiftMap = shifts.stream()
                .collect(Collectors.toMap(
                    s -> s.getName() + "_" + s.getStartTime() + "_" + s.getEndTime(),
                    s -> s
                ));
            
            // Данные посещаемости из JSON
            List<Attendance> attendanceRecords = List.of(
                createAttendance("2025-11-30", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-11-30", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-11-30", 8L, 6L, employeeMap, shiftMap),
                createAttendance("2025-11-30", 6L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-01", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-02", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-03", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-08", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-09", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-10", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-11", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-16", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-17", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-18", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-19", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-20", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-21", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-22", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-23", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-24", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-25", 2L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-26", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-27", 2L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-01", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-02", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-03", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-04", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-05", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-06", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-07", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-08", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-09", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-10", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-11", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-12", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-13", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-16", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-17", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-20", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-21", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-24", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-25", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-28", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-29", 3L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-26", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-27", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-18", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-19", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-10", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-11", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-01", 4L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-06", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-07", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-14", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-15", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-22", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-23", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-30", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-31", 4L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-04", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-05", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-06", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-07", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-08", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-09", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-12", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-13", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-14", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-15", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-20", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-21", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-28", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-29", 9L, 1L, employeeMap, shiftMap),
                createAttendance("2025-12-22", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-23", 9L, 2L, employeeMap, shiftMap),
                createAttendance("2025-12-01", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-02", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-09", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-10", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-17", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-18", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-25", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-26", 5L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-23", 6L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-24", 6L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-15", 6L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-16", 6L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-07", 6L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-08", 6L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-03", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-04", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-11", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-12", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-19", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-20", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-05", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-06", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-13", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-14", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-21", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-22", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-29", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-30", 8L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-27", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-28", 7L, 5L, employeeMap, shiftMap),
                createAttendance("2025-12-03", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-04", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-11", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-12", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-19", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-20", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-27", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-28", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-01", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-02", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-09", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-10", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-17", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-18", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-25", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-26", 6L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-29", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-30", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-21", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-22", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-23", 8L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-24", 8L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-15", 8L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-16", 8L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-13", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-14", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-07", 8L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-08", 8L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-05", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-06", 7L, 6L, employeeMap, shiftMap),
                createAttendance("2025-11-30", 3L, 7L, employeeMap, shiftMap),
                createAttendance("2025-12-31", 5L, 6L, employeeMap, shiftMap),
                createAttendance("2025-12-31", 6L, 5L, employeeMap, shiftMap)
            );
            
            // Фильтруем null записи (если сотрудник или смена не найдены)
            List<Attendance> validRecords = attendanceRecords.stream()
                .filter(a -> a != null && a.getEmployee() != null && a.getShift() != null)
                .collect(Collectors.toList());
            
            attendanceRepository.saveAll(validRecords);
            log.info("Инициализировано {} записей посещаемости", validRecords.size());
        } else {
            log.debug("Таблица посещаемости уже содержит данные, инициализация пропущена");
        }
    }
    
    private Attendance createAttendance(String dateStr, Long userId, Long shiftId, 
                                       Map<Long, Employee> employeeMap, 
                                       Map<String, Shift> shiftMap) {
        Employee employee = employeeMap.get(userId);
        if (employee == null) {
            return null;
        }
        
        // Находим смену по ID из исходных данных
        // shiftId 1 = "1" (01:00-13:00) для группы 1
        // shiftId 2 = "2" (13:00-01:00) для группы 1
        // shiftId 3 = "1А" (07:00-19:00) для группы 1
        // shiftId 4 = "2А" (19:00-07:00) для группы 1
        // shiftId 5 = "1" (07:00-19:00) для группы 2
        // shiftId 6 = "2" (19:00-07:00) для группы 2
        // shiftId 7 = "О" (00:00-00:00) для обеих групп
        // shiftId 39 = "8" (09:00-18:00) для группы 1
        // shiftId 40 = "8Х" (00:00-09:00) для группы 1
        
        Shift shift = findShiftById(shiftId, shiftMap);
        if (shift == null) {
            return null;
        }
        
        LocalDate date = LocalDate.parse(dateStr);
        return new Attendance(date, employee, shift, false, "");
    }
    
    private Shift findShiftById(Long shiftId, Map<String, Shift> shiftMap) {
        // Маппинг ID из JSON на реальные смены
        switch (shiftId.intValue()) {
            case 1: return shiftMap.get("1_01:00_13:00");
            case 2: return shiftMap.get("2_13:00_01:00");
            case 3: return shiftMap.get("1А_07:00_19:00");
            case 4: return shiftMap.get("2А_19:00_07:00");
            case 5: return shiftMap.get("1_07:00_19:00");
            case 6: return shiftMap.get("2_19:00_07:00");
            case 7: return shiftMap.get("О_00:00_00:00");
            case 39: return shiftMap.get("8_09:00_18:00");
            case 40: return shiftMap.get("8Х_00:00_09:00");
            default: return null;
        }
    }
}

