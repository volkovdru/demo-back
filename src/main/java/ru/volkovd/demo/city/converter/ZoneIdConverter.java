package ru.volkovd.demo.city.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.time.ZoneId;

@Converter(autoApply = false)
public class ZoneIdConverter implements AttributeConverter<ZoneId, String> {
    
    @Override
    public String convertToDatabaseColumn(ZoneId zoneId) {
        return zoneId != null ? zoneId.getId() : null;
    }

    @Override
    public ZoneId convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return null;
        }
        try {
            return ZoneId.of(dbData);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid timezone: " + dbData, e);
        }
    }
}