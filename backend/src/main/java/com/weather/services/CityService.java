package com.weather.services;

import com.weather.dto.CityDTO;
import com.weather.entities.City;
import com.weather.repositories.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service pour la gestion des villes
 * 
 * @author Weather Management Team
 */
@Service
@Transactional
public class CityService {

    @Autowired
    private CityRepository cityRepository;

    /**
     * Récupère toutes les villes
     * 
     * @return la liste de toutes les villes
     */
    public List<CityDTO> getAllCities() {
        return cityRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupère une ville par son ID
     * 
     * @param id l'ID de la ville
     * @return la ville
     * @throws RuntimeException si la ville n'existe pas
     */
    public CityDTO getCityById(Long id) {
        City city = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ville non trouvée avec l'ID : " + id));
        return convertToDTO(city);
    }

    /**
     * Crée une nouvelle ville
     * 
     * @param cityDTO les données de la ville
     * @return la ville créée
     */
    public CityDTO createCity(CityDTO cityDTO) {
        City city = new City();
        city.setName(cityDTO.getName());
        city.setCountry(cityDTO.getCountry());
        City savedCity = cityRepository.save(city);
        return convertToDTO(savedCity);
    }

    /**
     * Met à jour une ville
     * 
     * @param id l'ID de la ville
     * @param cityDTO les nouvelles données de la ville
     * @return la ville mise à jour
     * @throws RuntimeException si la ville n'existe pas
     */
    public CityDTO updateCity(Long id, CityDTO cityDTO) {
        City city = cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ville non trouvée avec l'ID : " + id));
        
        city.setName(cityDTO.getName());
        city.setCountry(cityDTO.getCountry());
        City updatedCity = cityRepository.save(city);
        return convertToDTO(updatedCity);
    }

    /**
     * Supprime une ville
     * 
     * @param id l'ID de la ville
     * @throws RuntimeException si la ville n'existe pas
     */
    public void deleteCity(Long id) {
        if (!cityRepository.existsById(id)) {
            throw new RuntimeException("Ville non trouvée avec l'ID : " + id);
        }
        cityRepository.deleteById(id);
    }

    /**
     * Convertit une entité City en DTO
     * 
     * @param city l'entité City
     * @return le DTO City
     */
    private CityDTO convertToDTO(City city) {
        return new CityDTO(city.getId(), city.getName(), city.getCountry());
    }
}

