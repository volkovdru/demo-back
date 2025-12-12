package ru.volkovd.demo.city.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.volkovd.demo.city.dto.CityRequest;
import ru.volkovd.demo.city.dto.CityResponse;
import ru.volkovd.demo.city.model.City;
import ru.volkovd.demo.city.repository.CityRepository;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CityService {
    private final CityRepository cityRepository;

    public List<CityResponse> getAllCities() {
        return cityRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CityResponse getCityById(Long id) {
        City city = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found with id: " + id));
        return mapToResponse(city);
    }

    @Transactional
    public CityResponse createCity(CityRequest request) {
        if (cityRepository.existsByName(request.getName())) {
            throw new RuntimeException("City with name '" + request.getName() + "' already exists");
        }

        // Валидация timezone
        ZoneId zoneId;
        try {
            zoneId = ZoneId.of(request.getTimezone());
        } catch (Exception e) {
            throw new RuntimeException("Invalid timezone: " + request.getTimezone(), e);
        }

        City city = new City();
        city.setName(request.getName());
        city.setTimezone(zoneId);

        City savedCity = cityRepository.save(city);
        return mapToResponse(savedCity);
    }

    @Transactional
    public CityResponse updateCity(Long id, CityRequest request) {
        City city = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found with id: " + id));

        // Проверяем, не занято ли имя другим городом
        if (cityRepository.existsByName(request.getName()) && 
            !city.getName().equals(request.getName())) {
            throw new RuntimeException("City with name '" + request.getName() + "' already exists");
        }

        // Валидация timezone
        ZoneId zoneId;
        try {
            zoneId = ZoneId.of(request.getTimezone());
        } catch (Exception e) {
            throw new RuntimeException("Invalid timezone: " + request.getTimezone(), e);
        }

        city.setName(request.getName());
        city.setTimezone(zoneId);

        City updatedCity = cityRepository.save(city);
        return mapToResponse(updatedCity);
    }

    @Transactional
    public void deleteCity(Long id) {
        if (!cityRepository.existsById(id)) {
            throw new RuntimeException("City not found with id: " + id);
        }
        cityRepository.deleteById(id);
    }

    private CityResponse mapToResponse(City city) {
        return new CityResponse(
                city.getId(),
                city.getName(),
                city.getTimezone() != null ? city.getTimezone().getId() : null
        );
    }
}