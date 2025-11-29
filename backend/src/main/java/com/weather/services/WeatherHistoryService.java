package com.weather.services;

import com.weather.dto.WeatherHistoryDTO;
import com.weather.entities.City;
import com.weather.entities.WeatherHistory;
import com.weather.repositories.CityRepository;
import com.weather.repositories.WeatherHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service pour la gestion de l'historique météorologique
 * 
 * @author Weather Management Team
 */
@Service
@Transactional
public class WeatherHistoryService {

    @Autowired
    private WeatherHistoryRepository weatherHistoryRepository;

    @Autowired
    private CityRepository cityRepository;

    /**
     * Récupère tous les historiques météorologiques
     * 
     * @return la liste de tous les historiques
     */
    public List<WeatherHistoryDTO> getAllWeatherHistory() {
        return weatherHistoryRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupère un historique météorologique par son ID
     * 
     * @param id l'ID de l'historique
     * @return l'historique météorologique
     * @throws RuntimeException si l'historique n'existe pas
     */
    public WeatherHistoryDTO getWeatherHistoryById(Long id) {
        WeatherHistory weatherHistory = weatherHistoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historique météorologique non trouvé avec l'ID : " + id));
        return convertToDTO(weatherHistory);
    }

    /**
     * Récupère tous les historiques météorologiques d'une ville
     * 
     * @param cityId l'ID de la ville
     * @return la liste des historiques météorologiques
     */
    public List<WeatherHistoryDTO> getWeatherHistoryByCityId(Long cityId) {
        return weatherHistoryRepository.findByCityId(cityId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Crée un nouvel historique météorologique
     * 
     * @param weatherHistoryDTO les données de l'historique
     * @return l'historique créé
     * @throws RuntimeException si la ville n'existe pas
     */
    public WeatherHistoryDTO createWeatherHistory(WeatherHistoryDTO weatherHistoryDTO) {
        City city = cityRepository.findById(weatherHistoryDTO.getCityId())
                .orElseThrow(() -> new RuntimeException("Ville non trouvée avec l'ID : " + weatherHistoryDTO.getCityId()));

        WeatherHistory weatherHistory = new WeatherHistory();
        weatherHistory.setTemperature(weatherHistoryDTO.getTemperature());
        weatherHistory.setHumidity(weatherHistoryDTO.getHumidity());
        weatherHistory.setDescription(weatherHistoryDTO.getDescription());
        weatherHistory.setDate(weatherHistoryDTO.getDate() != null ? weatherHistoryDTO.getDate() : java.time.LocalDateTime.now());
        weatherHistory.setCity(city);

        WeatherHistory savedWeatherHistory = weatherHistoryRepository.save(weatherHistory);
        return convertToDTO(savedWeatherHistory);
    }

    /**
     * Supprime un historique météorologique
     * 
     * @param id l'ID de l'historique
     * @throws RuntimeException si l'historique n'existe pas
     */
    public void deleteWeatherHistory(Long id) {
        if (!weatherHistoryRepository.existsById(id)) {
            throw new RuntimeException("Historique météorologique non trouvé avec l'ID : " + id);
        }
        weatherHistoryRepository.deleteById(id);
    }

    /**
     * Convertit une entité WeatherHistory en DTO
     * 
     * @param weatherHistory l'entité WeatherHistory
     * @return le DTO WeatherHistory
     */
    private WeatherHistoryDTO convertToDTO(WeatherHistory weatherHistory) {
        return new WeatherHistoryDTO(
                weatherHistory.getId(),
                weatherHistory.getTemperature(),
                weatherHistory.getHumidity(),
                weatherHistory.getDescription(),
                weatherHistory.getDate(),
                weatherHistory.getCity().getId(),
                weatherHistory.getCity().getName()
        );
    }
}

