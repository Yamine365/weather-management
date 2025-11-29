# 🌤️ Weather Management System

Application complète de gestion de la météo avec Spring Boot (Back-end) et React (Front-end), incluant un système d'authentification JWT et Spring Security.

## 📋 Table des matières

- [Description](#description)
- [Architecture](#architecture)
- [Technologies utilisées](#technologies-utilisées)
- [Structure du projet](#structure-du-projet)
- [Installation](#installation)
- [Utilisation](#utilisation)
- [API REST](#api-rest)
- [Sécurité](#sécurité)
- [Documentation Swagger](#documentation-swagger)
- [Diagramme UML](#diagramme-uml)

## 📝 Description

Cette application permet de :
- Gérer des villes (CRUD)
- Enregistrer et consulter l'historique météorologique par ville
- Authentifier les utilisateurs avec JWT
- Gérer les permissions selon les rôles (USER/ADMIN)

### Rôles et permissions

- **USER** : Accès en lecture seule (GET) pour les villes et l'historique météorologique
- **ADMIN** : Accès complet (CRUD) pour toutes les fonctionnalités

## 🏗️ Architecture

L'application est divisée en deux parties :

1. **Back-end** : API REST Spring Boot avec JWT et Spring Security
2. **Front-end** : Application React avec gestion d'état et routing

## 🛠️ Technologies utilisées

### Back-end
- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** (Authentification JWT)
- **Spring Data JPA**
- **postgresql Database** (Base de données )
- **Swagger/OpenAPI 3** (Documentation API)
- **Maven** (Gestion des dépendances)
- **JJWT** (Génération et validation des tokens JWT)

### Front-end
- **React 18.2.0**
- **React Router DOM** (Navigation)
- **Axios** (Appels HTTP)
- **CSS3** (Styling)

## 📁 Structure du projet

```
weather-management/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/weather/
│   │   │   │   ├── entities/          # Entités JPA
│   │   │   │   │   ├── City.java
│   │   │   │   │   ├── WeatherHistory.java
│   │   │   │   │   └── User.java
│   │   │   │   ├── repositories/      # Repositories JPA
│   │   │   │   │   ├── CityRepository.java
│   │   │   │   │   ├── WeatherHistoryRepository.java
│   │   │   │   │   └── UserRepository.java
│   │   │   │   ├── services/          # Services métier
│   │   │   │   │   ├── CityService.java
│   │   │   │   │   ├── WeatherHistoryService.java
│   │   │   │   │   └── UserService.java
│   │   │   │   ├── controllers/       # Controllers REST
│   │   │   │   │   ├── AuthController.java
│   │   │   │   │   ├── CityController.java
│   │   │   │   │   └── WeatherHistoryController.java
│   │   │   │   ├── dto/               # Data Transfer Objects
│   │   │   │   │   ├── CityDTO.java
│   │   │   │   │   ├── WeatherHistoryDTO.java
│   │   │   │   │   ├── LoginRequest.java
│   │   │   │   │   ├── RegisterRequest.java
│   │   │   │   │   └── JwtResponse.java
│   │   │   │   ├── security/          # Configuration sécurité
│   │   │   │   │   ├── JwtTokenProvider.java
│   │   │   │   │   ├── JwtAuthenticationFilter.java
│   │   │   │   │   └── CustomUserDetailsService.java
│   │   │   │   ├── config/            # Configuration
│   │   │   │   │   ├── SecurityConfig.java
│   │   │   │   │   ├── OpenApiConfig.java
│   │   │   │   │   └── WebConfig.java
│   │   │   │   └── enums/
│   │   │   │       └── Role.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
│
└── frontend/
    ├── public/
    │   └── index.html
    ├── src/
    │   ├── components/        # Composants React
    │   │   ├── Navbar.js
    │   │   └── PrivateRoute.js
    │   ├── pages/            # Pages de l'application
    │   │   ├── Login.js
    │   │   ├── Register.js
    │   │   ├── Dashboard.js
    │   │   ├── Cities.js
    │   │   └── WeatherHistory.js
    │   ├── services/         # Services API
    │   │   ├── authService.js
    │   │   └── apiService.js
    │   ├── context/          # Context React
    │   │   └── AuthContext.js
    │   ├── App.js
    │   ├── App.css
    │   ├── index.js
    │   └── index.css
    └── package.json
```

## 🚀 Installation

### Prérequis

- **Java 17** ou supérieur
- **Maven 3.6+**
- **Node.js 16+** et **npm**
- **Git**

### Installation du Back-end

1. Naviguez vers le dossier backend :
```bash
cd backend
```

2. Compilez le projet avec Maven :
```bash
mvn clean install
```

3. Lancez l'application :
```bash
mvn spring-boot:run
```

Le serveur backend sera accessible sur `http://localhost:5252`

### Installation du Front-end

1. Naviguez vers le dossier frontend :
```bash
cd frontend
```

2. Installez les dépendances :
```bash
npm install
```

3. Lancez l'application :
```bash
npm start
```

L'application frontend sera accessible sur `http://localhost:3000`

## 💻 Utilisation

### 1. Créer un compte

- Accédez à `http://localhost:3000/register`
- Remplissez le formulaire d'inscription
- Choisissez un rôle (USER ou ADMIN)

### 2. Se connecter

- Accédez à `http://localhost:3000/login`
- Entrez vos identifiants
- Vous recevrez un token JWT qui sera stocké automatiquement

### 3. Utiliser l'application

- **Dashboard** : Vue d'ensemble avec statistiques
- **Villes** : Gérer les villes (ADMIN uniquement pour créer/modifier/supprimer)
- **Météo** : Consulter et ajouter des historiques météorologiques (ADMIN uniquement pour créer/supprimer)

## 🔌 API REST

### Authentification

#### POST /api/auth/register
Inscription d'un nouvel utilisateur

**Body :**
```json
{
  "username": "testuser",
  "password": "123456",
  "email": "test@example.com ",
  "role": "USER"
}
```

#### POST /api/auth/login
Connexion et obtention du token JWT

**Body :**
```json
{
  "username": "testuser",
  "password": "123456"
}
```

**Response :**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "testuser",
  "role": "USER"
}
```

### Villes

#### GET /api/cities
Récupère toutes les villes (USER/ADMIN)

#### GET /api/cities/{id}
Récupère une ville par ID (USER/ADMIN)

#### POST /api/cities
Crée une nouvelle ville (ADMIN uniquement)

**Body :**
```json
{
  "name": "Paris",
  "country": "France"
}
```

#### PUT /api/cities/{id}
Met à jour une ville (ADMIN uniquement)

#### DELETE /api/cities/{id}
Supprime une ville (ADMIN uniquement)

### Historique Météorologique

#### GET /api/weather-history
Récupère tous les historiques (USER/ADMIN)

#### GET /api/weather-history/{id}
Récupère un historique par ID (USER/ADMIN)

#### GET /api/weather-history/city/{cityId}
Récupère les historiques d'une ville (USER/ADMIN)

#### POST /api/weather-history
Crée un nouvel historique (ADMIN uniquement)

**Body :**
```json
{
  "temperature": 22.5,
  "humidity": 65.0,
  "description": "Ensoleillé",
  "cityId": 1,
  "date": "2024-01-15T10:30:00"
}
```

#### DELETE /api/weather-history/{id}
Supprime un historique (ADMIN uniquement)

## 🔒 Sécurité

### Authentification JWT

- Les tokens JWT sont générés lors de la connexion
- Durée de validité : 24 heures (configurable dans `application.properties`)
- Le token doit être inclus dans le header `Authorization: Bearer <token>`

### Routes protégées

- **Publiques** : `/api/auth/login`, `/api/auth/register`, `/swagger-ui/**`, `/v3/api-docs/**`
- **USER/ADMIN** : GET sur `/api/cities`, `/api/weather-history`
- **ADMIN uniquement** : POST, PUT, DELETE sur toutes les routes

### Configuration

Les paramètres de sécurité sont configurés dans :
- `SecurityConfig.java` : Configuration Spring Security
- `application.properties` : Secret JWT et expiration

## 📚 Documentation Swagger

Une fois l'application lancée, accédez à la documentation Swagger :

**URL :** `http://localhost:5252/swagger-ui.html`

Vous pouvez :
- Voir toutes les API disponibles
- Tester les endpoints directement
- Voir les schémas de données
- Authentifier avec votre token JWT

## 📊 Diagramme UML

### Diagramme de classes

```mermaid
classDiagram
    class User {
        -Long id
        -String username
        -String password
        -String email
        -Role role
    }
    
    class City {
        -Long id
        -String name
        -String country
        +List~WeatherHistory~ weatherHistories
    }
    
    class WeatherHistory {
        -Long id
        -Double temperature
        -Double humidity
        -String description
        -LocalDateTime date
        +City city
    }
    
    class Role {
        <<enumeration>>
        USER
        ADMIN
    }
    
    City "1" --> "*" WeatherHistory : has
    User --> Role : has
    
    class CityService {
        +getAllCities()
        +getCityById(Long)
        +createCity(CityDTO)
        +updateCity(Long, CityDTO)
        +deleteCity(Long)
    }
    
    class WeatherHistoryService {
        +getAllWeatherHistory()
        +getWeatherHistoryById(Long)
        +getWeatherHistoryByCityId(Long)
        +createWeatherHistory(WeatherHistoryDTO)
        +deleteWeatherHistory(Long)
    }
    
    class UserService {
        +createUser(RegisterRequest)
        +findByUsername(String)
    }
    
    class AuthController {
        +register(RegisterRequest)
        +login(LoginRequest)
    }
    
    class CityController {
        +getAllCities()
        +getCityById(Long)
        +createCity(CityDTO)
        +updateCity(Long, CityDTO)
        +deleteCity(Long)
    }
    
    class WeatherHistoryController {
        +getAllWeatherHistory()
        +getWeatherHistoryById(Long)
        +getWeatherHistoryByCityId(Long)
        +createWeatherHistory(WeatherHistoryDTO)
        +deleteWeatherHistory(Long)
    }
    
    CityService --> City
    WeatherHistoryService --> WeatherHistory
    WeatherHistoryService --> City
    UserService --> User
    AuthController --> UserService
    CityController --> CityService
    WeatherHistoryController --> WeatherHistoryService
```

### Diagramme de séquence - Authentification

```mermaid
sequenceDiagram
    participant Client
    participant AuthController
    participant UserService
    participant UserRepository
    participant JwtTokenProvider
    participant SecurityContext
    
    Client->>AuthController: POST /api/auth/login
    AuthController->>UserService: findByUsername(username)
    UserService->>UserRepository: findByUsername(username)
    UserRepository-->>UserService: User
    UserService-->>AuthController: User
    AuthController->>JwtTokenProvider: generateToken(authentication)
    JwtTokenProvider-->>AuthController: JWT Token
    AuthController->>SecurityContext: setAuthentication()
    AuthController-->>Client: JwtResponse (token, username, role)
```

### Diagramme de séquence - Création d'un historique météo

```mermaid
sequenceDiagram
    participant Client
    participant WeatherHistoryController
    participant WeatherHistoryService
    participant CityRepository
    participant WeatherHistoryRepository
    
    Client->>WeatherHistoryController: POST /api/weather-history (avec JWT)
    WeatherHistoryController->>WeatherHistoryService: createWeatherHistory(WeatherHistoryDTO)
    WeatherHistoryService->>CityRepository: findById(cityId)
    CityRepository-->>WeatherHistoryService: City
    WeatherHistoryService->>WeatherHistoryRepository: save(WeatherHistory)
    WeatherHistoryRepository-->>WeatherHistoryService: WeatherHistory
    WeatherHistoryService-->>WeatherHistoryController: WeatherHistoryDTO
    WeatherHistoryController-->>Client: 201 Created + WeatherHistoryDTO
```

## 🧪 Tests

### Tester avec cURL

#### Inscription
```bash
curl -X POST http://localhost:5252/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "123456",
    "email": "test@example.com",
    "role": "USER"
  }'
```

#### Connexion
```bash
curl -X POST http://localhost:5252/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "123456"
  }'
```

#### Récupérer les villes (avec token)
```bash
curl -X GET http://localhost:5252/api/cities \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 📝 Notes importantes

- La base de données postgresql est en mémoire, les données seront perdues au redémarrage
- Pour une utilisation en production, configurez une base de données persistante (PostgreSQL, MySQL, etc.)
- Le secret JWT dans `application.properties` doit être changé en production
- Le front-end est configuré pour se connecter à `http://localhost:5252`

## 🐛 Dépannage

### Le backend ne démarre pas
- Vérifiez que Java 17 est installé : `java -version`
- Vérifiez que le port 5252 n'est pas utilisé

### Le frontend ne se connecte pas au backend
- Vérifiez que le backend est lancé sur le port 5252
- Vérifiez la configuration CORS dans `SecurityConfig.java`

### Erreur 401 Unauthorized
- Vérifiez que le token JWT est valide
- Vérifiez que le token est inclus dans le header `Authorization: Bearer <token>`

## 📄 Licence

Ce projet est fourni à des fins éducatives.

## 👥 Auteurs

Weather Management Team

---

**Version :** 1.0.0  
**Dernière mise à jour :** 2025

