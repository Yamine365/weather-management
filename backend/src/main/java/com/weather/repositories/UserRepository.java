package com.weather.repositories;

import com.weather.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository pour l'entité User
 * 
 * @author Weather Management Team
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Trouve un utilisateur par son nom d'utilisateur
     * 
     * @param username le nom d'utilisateur
     * @return un Optional contenant l'utilisateur s'il existe
     */
    Optional<User> findByUsername(String username);
    
    /**
     * Vérifie si un utilisateur existe par son nom d'utilisateur
     * 
     * @param username le nom d'utilisateur
     * @return true si l'utilisateur existe, false sinon
     */
    boolean existsByUsername(String username);
    
    /**
     * Vérifie si un utilisateur existe par son email
     * 
     * @param email l'email
     * @return true si l'utilisateur existe, false sinon
     */
    boolean existsByEmail(String email);
}

