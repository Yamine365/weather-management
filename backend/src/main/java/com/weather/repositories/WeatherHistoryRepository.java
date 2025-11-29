package com.weather.repositories;

import com.weather.entities.WeatherHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'entité WeatherHistory
 * 
 * @author Weather Management Team
 */
@Repository
public interface WeatherHistoryRepository extends JpaRepository<WeatherHistory, Long> {
    
    /**
     * Trouve tous les historiques météorologiques d'une ville
     * 
     * @param cityId l'ID de la ville
     * @return une liste d'historiques météorologiques
     */
    List<WeatherHistory> findByCityId(Long cityId);
}

