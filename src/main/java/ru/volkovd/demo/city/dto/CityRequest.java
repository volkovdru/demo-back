package ru.volkovd.demo.city.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CityRequest {
    @NotBlank(message = "City name is required")
    private String name;
    
    @NotBlank(message = "Timezone is required")
    @Pattern(regexp = "^[A-Za-z_]+(/[A-Za-z_]+)*$|^UTC$", 
             message = "Invalid timezone format. Use format like 'Europe/Moscow', 'America/New_York', or 'UTC'")
    private String timezone;
}