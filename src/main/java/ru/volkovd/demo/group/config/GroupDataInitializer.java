package ru.volkovd.demo.group.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.volkovd.demo.group.model.Group;
import ru.volkovd.demo.group.repository.GroupRepository;
import ru.volkovd.demo.shift.model.Shift;
import ru.volkovd.demo.shift.repository.ShiftRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
@Order(2)
public class GroupDataInitializer implements ApplicationRunner {
    
    private final GroupRepository groupRepository;
    private final ShiftRepository shiftRepository;

    @Override
    public void run(ApplicationArguments args) {
        if (groupRepository.count() == 0) {
            log.info("Инициализация начальных данных для групп...");
            
            // Создаем группы
            Group group1 = new Group("1");
            Group group2 = new Group("2");
            
            List<Group> groups = List.of(group1, group2);
            groups = groupRepository.saveAll(groups);
            
            // Получаем сохраненные группы с ID
            Group savedGroup1 = groups.get(0);
            Group savedGroup2 = groups.get(1);
            
            // Получаем все смены
            List<Shift> allShifts = shiftRepository.findAll();
            
            // Устанавливаем связи для группы 1: смены с ID 1, 2, 3, 4, 39, 7, 40
            // Используем комбинацию имени и времени для идентификации
            Set<Shift> group1Shifts = new HashSet<>();
            for (Shift shift : allShifts) {
                String shiftName = shift.getName();
                String startTime = shift.getStartTime().toString();
                String endTime = shift.getEndTime().toString();
                
                // Группа 1: "1" (01:00-13:00), "2" (13:00-01:00), "1А" (07:00-19:00), 
                // "2А" (19:00-07:00), "О" (00:00-00:00), "8" (09:00-18:00), "8Х" (00:00-09:00)
                if (shiftName.equals("1") && startTime.equals("01:00") && endTime.equals("13:00")) {
                    group1Shifts.add(shift);
                } else if (shiftName.equals("2") && startTime.equals("13:00") && endTime.equals("01:00")) {
                    group1Shifts.add(shift);
                } else if (shiftName.equals("1А")) {
                    group1Shifts.add(shift);
                } else if (shiftName.equals("2А")) {
                    group1Shifts.add(shift);
                } else if (shiftName.equals("О") && startTime.equals("00:00") && endTime.equals("00:00")) {
                    group1Shifts.add(shift);
                } else if (shiftName.equals("8")) {
                    group1Shifts.add(shift);
                } else if (shiftName.equals("8Х")) {
                    group1Shifts.add(shift);
                }
            }
            savedGroup1.setShifts(group1Shifts);
            
            // Устанавливаем связи для группы 2: смены с ID 5, 6, 7
            // Группа 2: "1" (07:00-19:00), "2" (19:00-07:00), "О" (00:00-00:00)
            Set<Shift> group2Shifts = new HashSet<>();
            for (Shift shift : allShifts) {
                String shiftName = shift.getName();
                String startTime = shift.getStartTime().toString();
                String endTime = shift.getEndTime().toString();
                
                if (shiftName.equals("1") && startTime.equals("07:00") && endTime.equals("19:00")) {
                    group2Shifts.add(shift);
                } else if (shiftName.equals("2") && startTime.equals("19:00") && endTime.equals("07:00")) {
                    group2Shifts.add(shift);
                } else if (shiftName.equals("О") && startTime.equals("00:00") && endTime.equals("00:00")) {
                    group2Shifts.add(shift);
                }
            }
            savedGroup2.setShifts(group2Shifts);
            
            groupRepository.saveAll(List.of(savedGroup1, savedGroup2));
            
            log.info("Инициализировано {} групп", groups.size());
        } else {
            log.debug("Таблица групп уже содержит данные, инициализация пропущена");
        }
    }
}

