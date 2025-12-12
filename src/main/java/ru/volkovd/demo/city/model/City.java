package ru.volkovd.demo.city.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.ZoneId;
import ru.volkovd.demo.city.converter.ZoneIdConverter;

@Entity
@Table(name = "cities")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "gmt_timezone", nullable = false, length = 50)
    @Convert(converter = ZoneIdConverter.class)
    private ZoneId timezone;
}