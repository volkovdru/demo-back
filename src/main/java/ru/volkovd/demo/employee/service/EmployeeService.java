package ru.volkovd.demo.employee.service;

import ru.volkovd.demo.employee.dto.EmployeeDto;
import ru.volkovd.demo.employee.model.Employee;
import ru.volkovd.demo.group.model.Group;
import ru.volkovd.demo.city.model.City;
import ru.volkovd.demo.employee.repository.EmployeeRepository;
import ru.volkovd.demo.group.repository.GroupRepository;
import ru.volkovd.demo.city.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private GroupRepository groupRepository;
    
    @Autowired
    private CityRepository cityRepository;
    
    public List<EmployeeDto> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(this::convertToDto) 
                .collect(Collectors.toList());
    }
    
    public Optional<EmployeeDto> getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(this::convertToDto);
    }
    
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = new Employee();
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setMiddleName(employeeDto.getMiddleName());
        employee.setBirthDate(employeeDto.getBirthDate());
        employee.setPosition(employeeDto.getPosition());
        
        // Устанавливаем группу, если указана
        if (employeeDto.getGroupId() != null) {
            Group group = groupRepository.findById(employeeDto.getGroupId())
                    .orElseThrow(() -> new RuntimeException("Группа не найдена"));
            employee.setGroup(group);
        }
        
        if (employeeDto.getCityId() != null) {
            City city = cityRepository.findById(employeeDto.getCityId())
                    .orElseThrow(() -> new RuntimeException("Город не найден"));
            employee.setCity(city);
        }
        
        Employee savedEmployee = employeeRepository.save(employee);
        return convertToDto(savedEmployee);
    }
    
    public Optional<EmployeeDto> updateEmployee(Long id, EmployeeDto employeeDto) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setFirstName(employeeDto.getFirstName());
                    employee.setLastName(employeeDto.getLastName());
                    employee.setMiddleName(employeeDto.getMiddleName());
                    employee.setBirthDate(employeeDto.getBirthDate());
                    employee.setPosition(employeeDto.getPosition());
                    
                    // Обновляем группу
                    if (employeeDto.getGroupId() != null) {
                        Group group = groupRepository.findById(employeeDto.getGroupId())
                                .orElseThrow(() -> new RuntimeException("Группа не найдена"));
                        employee.setGroup(group);
                    } else {
                        employee.setGroup(null);
                    }
                    
                    // Обновляем город
                    if (employeeDto.getCityId() != null) {
                        City city = cityRepository.findById(employeeDto.getCityId())
                                .orElseThrow(() -> new RuntimeException("Город не найден"));
                        employee.setCity(city);
                    } else {
                        employee.setCity(null);
                    }
                    
                    Employee savedEmployee = employeeRepository.save(employee);
                    return convertToDto(savedEmployee);
                });
    }
    
    public boolean deleteEmployee(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isPresent()) {
            employeeRepository.delete(employee.get());
            return true;
        }
        return false;
    }
    
    public List<EmployeeDto> searchEmployees(String query) {
        return employeeRepository.searchEmployees(query).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    private EmployeeDto convertToDto(Employee employee) {
        EmployeeDto dto = new EmployeeDto();
        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setMiddleName(employee.getMiddleName());
        dto.setBirthDate(employee.getBirthDate());
        dto.setPosition(employee.getPosition());
        
        if (employee.getGroup() != null) {
            dto.setGroupId(employee.getGroup().getId());
            dto.setGroupName(employee.getGroup().getName());
        }
        
        if (employee.getCity() != null) {
            dto.setCityId(employee.getCity().getId());
            dto.setCityName(employee.getCity().getName());
        }
        
        return dto;
    }
} 