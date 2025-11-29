package com.weather.controllers;

import com.weather.dto.JwtResponse;
import com.weather.dto.LoginRequest;
import com.weather.dto.RegisterRequest;
import com.weather.entities.User;
import com.weather.security.JwtTokenProvider;
import com.weather.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * Controller pour l'authentification
 * 
 * @author Weather Management Team
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentification", description = "API pour l'authentification des utilisateurs")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private UserService userService;

    /**
     * Endpoint pour l'inscription d'un nouvel utilisateur
     * 
     * @param registerRequest les données d'inscription
     * @return une réponse de succès
     */
    @PostMapping("/register")
    @Operation(summary = "Inscription d'un nouvel utilisateur", description = "Permet de créer un nouveau compte utilisateur")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        try {
            User user = userService.createUser(registerRequest);
            return ResponseEntity.ok().body("Utilisateur créé avec succès : " + user.getUsername());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint pour la connexion d'un utilisateur
     * 
     * @param loginRequest les données de connexion
     * @return le token JWT et les informations de l'utilisateur
     */
    @PostMapping("/login")
    @Operation(summary = "Connexion d'un utilisateur", description = "Permet à un utilisateur de se connecter et d'obtenir un token JWT")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = tokenProvider.generateToken(authentication);

            User user = userService.findByUsername(loginRequest.getUsername());
            JwtResponse jwtResponse = new JwtResponse(jwt, user.getUsername(), user.getRole().name());

            return ResponseEntity.ok(jwtResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Nom d'utilisateur ou mot de passe incorrect");
        }
    }
}

