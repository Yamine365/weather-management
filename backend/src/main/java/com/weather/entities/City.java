package com.weather.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

/**
 * Entité City représentant une ville
 * 
 * @author Weather Management Team
 */
@Entity
@Table(name = "cities")
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la ville est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom de la ville doit contenir entre 2 et 100 caractères")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Le pays est obligatoire")
    @Size(min = 2, max = 100, message = "Le pays doit contenir entre 2 et 100 caractères")
    @Column(nullable = false)
    private String country;

    // Relation OneToMany avec WeatherHistory
    @OneToMany(mappedBy = "city", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WeatherHistory> weatherHistories = new ArrayList<>();

    // Constructeurs
    public City() {
    }

    public City(String name, String country) {
        this.name = name;
        this.country = country;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public List<WeatherHistory> getWeatherHistories() {
        return weatherHistories;
    }

    public void setWeatherHistories(List<WeatherHistory> weatherHistories) {
        this.weatherHistories = weatherHistories;
    }
}

