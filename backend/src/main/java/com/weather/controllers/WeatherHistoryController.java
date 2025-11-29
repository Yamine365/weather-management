package com.weather.controllers;

import com.weather.dto.WeatherHistoryDTO;
import com.weather.services.WeatherHistoryService;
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
 * Controller pour la gestion de l'historique météorologique
 * 
 * @author Weather Management Team
 */
@RestController
@RequestMapping("/api/weather-history")
@Tag(name = "Historique Météorologique", description = "API pour la gestion de l'historique météorologique")
@CrossOrigin(origins = "http://localhost:3000")
@SecurityRequirement(name = "bearerAuth")
public class WeatherHistoryController {

    @Autowired
    private WeatherHistoryService weatherHistoryService;

    /**
     * Récupère tous les historiques météorologiques
     * 
     * @return la liste de tous les historiques
     */
    @GetMapping
    @Operation(summary = "Récupérer tous les historiques", description = "Permet de récupérer tous les historiques météorologiques (USER/ADMIN)")
    public ResponseEntity<List<WeatherHistoryDTO>> getAllWeatherHistory() {
        List<WeatherHistoryDTO> weatherHistory = weatherHistoryService.getAllWeatherHistory();
        return ResponseEntity.ok(weatherHistory);
    }

    /**
     * Récupère un historique météorologique par son ID
     * 
     * @param id l'ID de l'historique
     * @return l'historique météorologique
     */
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un historique par ID", description = "Permet de récupérer un historique spécifique par son ID (USER/ADMIN)")
    public ResponseEntity<WeatherHistoryDTO> getWeatherHistoryById(@PathVariable Long id) {
        try {
            WeatherHistoryDTO weatherHistory = weatherHistoryService.getWeatherHistoryById(id);
            return ResponseEntity.ok(weatherHistory);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Récupère tous les historiques météorologiques d'une ville
     * 
     * @param cityId l'ID de la ville
     * @return la liste des historiques météorologiques
     */
    @GetMapping("/city/{cityId}")
    @Operation(summary = "Récupérer les historiques d'une ville", description = "Permet de récupérer tous les historiques météorologiques d'une ville spécifique (USER/ADMIN)")
    public ResponseEntity<List<WeatherHistoryDTO>> getWeatherHistoryByCityId(@PathVariable Long cityId) {
        List<WeatherHistoryDTO> weatherHistory = weatherHistoryService.getWeatherHistoryByCityId(cityId);
        return ResponseEntity.ok(weatherHistory);
    }

    /**
     * Crée un nouvel historique météorologique
     * 
     * @param weatherHistoryDTO les données de l'historique
     * @return l'historique créé
     */
    @PostMapping
    @Operation(summary = "Créer un nouvel historique", description = "Permet de créer un nouvel historique météorologique (ADMIN uniquement)")
    public ResponseEntity<?> createWeatherHistory(@Valid @RequestBody WeatherHistoryDTO weatherHistoryDTO) {
        try {
            WeatherHistoryDTO createdWeatherHistory = weatherHistoryService.createWeatherHistory(weatherHistoryDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdWeatherHistory);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Supprime un historique météorologique
     * 
     * @param id l'ID de l'historique
     * @return une réponse de succès
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un historique", description = "Permet de supprimer un historique météorologique (ADMIN uniquement)")
    public ResponseEntity<?> deleteWeatherHistory(@PathVariable Long id) {
        try {
            weatherHistoryService.deleteWeatherHistory(id);
            return ResponseEntity.ok().body("Historique météorologique supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

