package com.weather.controllers;

import com.weather.dto.CityDTO;
import com.weather.services.CityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller pour la gestion des villes
 * 
 * @author Weather Management Team
 */
@RestController
@RequestMapping("/api/cities")
@Tag(name = "Villes", description = "API pour la gestion des villes")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class CityController {

    @Autowired
    private CityService cityService;

    /**
     * Récupère toutes les villes
     * 
     * @return la liste de toutes les villes
     */
    @GetMapping
    @Operation(summary = "Récupérer toutes les villes", description = "Permet de récupérer la liste de toutes les villes (USER/ADMIN)")
    public ResponseEntity<List<CityDTO>> getAllCities() {
        List<CityDTO> cities = cityService.getAllCities();
        return ResponseEntity.ok(cities);
    }

    /**
     * Récupère une ville par son ID
     * 
     * @param id l'ID de la ville
     * @return la ville
     */
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une ville par ID", description = "Permet de récupérer une ville spécifique par son ID (USER/ADMIN)")
    public ResponseEntity<CityDTO> getCityById(@PathVariable Long id) {
        try {
            CityDTO city = cityService.getCityById(id);
            return ResponseEntity.ok(city);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Crée une nouvelle ville
     * 
     * @param cityDTO les données de la ville
     * @return la ville créée
     */
    @PostMapping
    @Operation(summary = "Créer une nouvelle ville", description = "Permet de créer une nouvelle ville (ADMIN uniquement)")
    public ResponseEntity<?> createCity(@Valid @RequestBody CityDTO cityDTO) {
        try {
            CityDTO createdCity = cityService.createCity(cityDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCity);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Met à jour une ville
     * 
     * @param id l'ID de la ville
     * @param cityDTO les nouvelles données de la ville
     * @return la ville mise à jour
     */
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une ville", description = "Permet de mettre à jour une ville existante (ADMIN uniquement)")
    public ResponseEntity<?> updateCity(@PathVariable Long id, @Valid @RequestBody CityDTO cityDTO) {
        try {
            CityDTO updatedCity = cityService.updateCity(id, cityDTO);
            return ResponseEntity.ok(updatedCity);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Supprime une ville
     * 
     * @param id l'ID de la ville
     * @return une réponse de succès
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une ville", description = "Permet de supprimer une ville (ADMIN uniquement)")
    public ResponseEntity<?> deleteCity(@PathVariable Long id) {
        try {
            cityService.deleteCity(id);
            return ResponseEntity.ok().body("Ville supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

