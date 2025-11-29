package com.weather.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * Entité WeatherHistory représentant un historique météorologique
 * 
 * @author Weather Management Team
 */
@Entity
@Table(name = "weather_history")
public class WeatherHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La température est obligatoire")
    @Column(nullable = false)
    private Double temperature;

    @NotNull(message = "L'humidité est obligatoire")
    @Column(nullable = false)
    private Double humidity;

    @NotBlank(message = "La description est obligatoire")
    @Column(nullable = false, length = 500)
    private String description;

    @NotNull(message = "La date est obligatoire")
    @Column(nullable = false)
    private LocalDateTime date;

    // Relation ManyToOne avec City
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    // Constructeurs
    public WeatherHistory() {
    }

    public WeatherHistory(Double temperature, Double humidity, String description, LocalDateTime date, City city) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.description = description;
        this.date = date;
        this.city = city;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
}

