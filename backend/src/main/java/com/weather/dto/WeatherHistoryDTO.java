package com.weather.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * DTO pour l'entité WeatherHistory
 * 
 * @author Weather Management Team
 */
public class WeatherHistoryDTO {

    private Long id;

    @NotNull(message = "La température est obligatoire")
    private Double temperature;

    @NotNull(message = "L'humidité est obligatoire")
    private Double humidity;

    @NotBlank(message = "La description est obligatoire")
    private String description;

    @NotNull(message = "La date est obligatoire")
    private LocalDateTime date;

    @NotNull(message = "L'ID de la ville est obligatoire")
    private Long cityId;

    private String cityName;

    // Constructeurs
    public WeatherHistoryDTO() {
    }

    public WeatherHistoryDTO(Long id, Double temperature, Double humidity, String description, 
                            LocalDateTime date, Long cityId, String cityName) {
        this.id = id;
        this.temperature = temperature;
        this.humidity = humidity;
        this.description = description;
        this.date = date;
        this.cityId = cityId;
        this.cityName = cityName;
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

    public Long getCityId() {
        return cityId;
    }

    public void setCityId(Long cityId) {
        this.cityId = cityId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
}

