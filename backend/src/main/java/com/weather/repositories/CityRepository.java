package com.weather.repositories;

import com.weather.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour l'entité City
 * 
 * @author Weather Management Team
 */
@Repository
public interface CityRepository extends JpaRepository<City, Long> {
}

