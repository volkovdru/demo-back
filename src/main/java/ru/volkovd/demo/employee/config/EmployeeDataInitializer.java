package ru.volkovd.demo.employee.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.volkovd.demo.city.model.City;
import ru.volkovd.demo.city.repository.CityRepository;
import ru.volkovd.demo.employee.model.Employee;
import ru.volkovd.demo.employee.repository.EmployeeRepository;
import ru.volkovd.demo.group.model.Group;
import ru.volkovd.demo.group.repository.GroupRepository;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
@Order(3)
public class EmployeeDataInitializer implements ApplicationRunner {
    
    private final EmployeeRepository employeeRepository;
    private final GroupRepository groupRepository;
    private final CityRepository cityRepository;

    @Override
    public void run(ApplicationArguments args) {
        if (employeeRepository.count() == 0) {
            log.info("Инициализация начальных данных для сотрудников...");
            
            // Получаем группы и города
            Group group1 = groupRepository.findByName("1").orElse(null);
            Group group2 = groupRepository.findByName("2").orElse(null);
            
            City moscow = cityRepository.findByName("Москва").orElse(null);
            City samara = cityRepository.findByName("Самара").orElse(null);
            City khabarovsk = cityRepository.findByName("Хабаровск").orElse(null);
            City krasnodar = cityRepository.findByName("Краснодар").orElse(null);
            
            List<Employee> initialEmployees = List.of(
                new Employee("Дмитрий", "Колотущенко", "Николаевич", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Георгий", "Цой", "Андреевич", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Никита", "Бобров", "Сергеевич", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Родион", "Зуяков", "Александрович", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Владимир", "Котельников", "Сергеевич", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Алексей", "Матвеев", "Геннадьевич", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Антон", "Сиднев", "Олегович", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Дмитрий", "Савинков", "Александрович", 
                    LocalDate.of(1990, 1, 1), "1"),
                new Employee("Девильен", "Даниил", "Викторович", 
                    LocalDate.of(1990, 1, 1), "Дежурный")
            );
            
            // Устанавливаем связи
            initialEmployees.get(0).setCity(khabarovsk); // Колотущенко - без группы, Хабаровск
            initialEmployees.get(1).setGroup(group1); // Цой - группа 1, Хабаровск
            initialEmployees.get(1).setCity(khabarovsk);
            initialEmployees.get(2).setGroup(group1); // Бобров - группа 1, Москва
            initialEmployees.get(2).setCity(moscow);
            initialEmployees.get(3).setGroup(group1); // Зуяков - группа 1, Краснодар
            initialEmployees.get(3).setCity(krasnodar);
            initialEmployees.get(4).setGroup(group2); // Котельников - группа 2, Самара
            initialEmployees.get(4).setCity(samara);
            initialEmployees.get(5).setGroup(group2); // Матвеев - группа 2, Самара
            initialEmployees.get(5).setCity(samara);
            initialEmployees.get(6).setGroup(group2); // Сиднев - группа 2, Москва
            initialEmployees.get(6).setCity(moscow);
            initialEmployees.get(7).setGroup(group2); // Савинков - группа 2, Самара
            initialEmployees.get(7).setCity(samara);
            initialEmployees.get(8).setGroup(group1); // Даниил - группа 1, Москва
            initialEmployees.get(8).setCity(moscow);
            
            employeeRepository.saveAll(initialEmployees);
            log.info("Инициализировано {} сотрудников", initialEmployees.size());
        } else {
            log.debug("Таблица сотрудников уже содержит данные, инициализация пропущена");
        }
    }
}

