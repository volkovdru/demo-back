package ru.volkovd.demo.shift.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.volkovd.demo.shift.model.Shift;
import ru.volkovd.demo.shift.repository.ShiftRepository;

import java.time.LocalTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
@Order(1)
public class ShiftDataInitializer implements ApplicationRunner {
    
    private final ShiftRepository shiftRepository;

    @Override
    public void run(ApplicationArguments args) {
        if (shiftRepository.count() == 0) {
            log.info("Инициализация начальных данных для смен...");
            
            List<Shift> initialShifts = List.of(
                new Shift("1", LocalTime.of(1, 0), LocalTime.of(13, 0)),
                new Shift("2", LocalTime.of(13, 0), LocalTime.of(1, 0)),
                new Shift("1А", LocalTime.of(7, 0), LocalTime.of(19, 0)),
                new Shift("2А", LocalTime.of(19, 0), LocalTime.of(7, 0)),
                new Shift("1", LocalTime.of(7, 0), LocalTime.of(19, 0)),
                new Shift("2", LocalTime.of(19, 0), LocalTime.of(7, 0)),
                new Shift("О", LocalTime.of(0, 0), LocalTime.of(0, 0)),
                new Shift("8", LocalTime.of(9, 0), LocalTime.of(18, 0)),
                new Shift("8Х", LocalTime.of(0, 0), LocalTime.of(9, 0))
            );
            
            shiftRepository.saveAll(initialShifts);
            log.info("Инициализировано {} смен", initialShifts.size());
        } else {
            log.debug("Таблица смен уже содержит данные, инициализация пропущена");
        }
    }
}


