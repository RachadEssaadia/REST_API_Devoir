package org.example.rest_api_devoir.service;

import org.example.rest_api_devoir.model.User;
import org.example.rest_api_devoir.model.Location;

import org.example.rest_api_devoir.repository.UserRepository;

import org.example.rest_api_devoir.dto.UserCreateDto;
import org.example.rest_api_devoir.dto.UserUpdateDto;
import org.example.rest_api_devoir.dto.UserFullDTO;
import org.example.rest_api_devoir.dto.LocationDto;

import org.example.rest_api_devoir.mapper.UserMapper;
import org.example.rest_api_devoir.exception.ResourceNotFoundException;
import org.example.rest_api_devoir.exception.InvalidParameterException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.example.rest_api_devoir.repository.ModelRepository;
import org.example.rest_api_devoir.repository.EvaluationRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ModelRepository modelRepository;
    private final EvaluationRepository evaluationRepository;

    public UserService(
            UserRepository userRepository,
            ModelRepository modelRepository,
            EvaluationRepository evaluationRepository) {

        this.userRepository = userRepository;
        this.modelRepository = modelRepository;
        this.evaluationRepository = evaluationRepository;
    }

    // 1. Récupérer tous les utilisateurs avec pagination
    public Page<User> getAllUsers(int page, int limit) {

        if (page < 0 || limit < 1 || limit > 100) {
            throw new InvalidParameterException(
                    "Paramètres de pagination invalides."
            );
        }

        Pageable pageable = PageRequest.of(
                page,
                limit,
                Sort.by(Sort.Direction.DESC, "registerDate")
        );

        return userRepository.findAll(pageable);
    }

    // 2. Récupérer un utilisateur par son identifiant
    public User getUserById(String id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "error.user.not_found",
                                id
                        )
                );
    }

    // 3. Créer un utilisateur
    @Transactional
    public UserFullDTO createUser(UserCreateDto dto) {

        // Vérifier si l'email existe déjà
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalStateException("Cet email existe déjà.");
        }

        // Créer une nouvelle entité User
        User user = new User();

        user.setTitle(dto.getTitle());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setOrganization(dto.getOrganization());
        user.setDateOfBirth(dto.getDateOfBirth());
        user.setPhone(dto.getPhone());
        user.setPicture(dto.getPicture());

        // Ajouter la localisation si elle existe
        if (dto.getLocation() != null) {
            user.setLocation(toLocation(dto.getLocation()));
        }

        // Enregistrer dans la base de données
        User savedUser = userRepository.save(user);

        // Convertir l'entité en DTO
        return UserMapper.toFullDto(savedUser);
    }

    // 4. Modifier partiellement un utilisateur (PATCH)
    @Transactional
    public UserFullDTO updateUser(String id, UserUpdateDto dto) {

        // Vérifier que l'utilisateur existe
        User user = getUserById(id);

        // Modifier uniquement les champs envoyés
        if (dto.getTitle() != null) {
            user.setTitle(dto.getTitle());
        }

        if (dto.getFirstName() != null) {
            user.setFirstName(dto.getFirstName());
        }

        if (dto.getLastName() != null) {
            user.setLastName(dto.getLastName());
        }

        if (dto.getOrganization() != null) {
            user.setOrganization(dto.getOrganization());
        }

        if (dto.getDateOfBirth() != null) {
            user.setDateOfBirth(dto.getDateOfBirth());
        }

        if (dto.getPhone() != null) {
            user.setPhone(dto.getPhone());
        }

        if (dto.getPicture() != null) {
            user.setPicture(dto.getPicture());
        }

        // Mise à jour partielle de la localisation
        if (dto.getLocation() != null) {

            Location location = user.getLocation();

            if (location == null) {
                location = new Location();
            }

            LocationDto locationDto = dto.getLocation();

            if (locationDto.getStreet() != null) {
                location.setStreet(locationDto.getStreet());
            }

            if (locationDto.getCity() != null) {
                location.setCity(locationDto.getCity());
            }

            if (locationDto.getState() != null) {
                location.setState(locationDto.getState());
            }

            if (locationDto.getCountry() != null) {
                location.setCountry(locationDto.getCountry());
            }

            if (locationDto.getTimezone() != null) {
                location.setTimezone(locationDto.getTimezone());
            }

            user.setLocation(location);
        }

        // Enregistrer les modifications
        User updatedUser = userRepository.save(user);

        // Retourner le DTO complet
        return UserMapper.toFullDto(updatedUser);
    }

    // 5. Conversion LocationDto vers Location
    private Location toLocation(LocationDto dto) {

        Location location = new Location();

        location.setStreet(dto.getStreet());
        location.setCity(dto.getCity());
        location.setState(dto.getState());
        location.setCountry(dto.getCountry());
        location.setTimezone(dto.getTimezone());

        return location;
    }

    // 6. Supprimer un utilisateur
    @Transactional
    public String deleteUser(String id) {

        // Vérifier que l'utilisateur existe
        User user = getUserById(id);

        // Vérifier s'il possède des modèles
        if (modelRepository.existsByOwner_Id(id)) {
            throw new IllegalStateException(
                    "Impossible de supprimer cet utilisateur : il possède des modèles."
            );
        }

        // Vérifier s'il possède des évaluations
        if (evaluationRepository.existsByAuthor_Id(id)) {
            throw new IllegalStateException(
                    "Impossible de supprimer cet utilisateur : il possède des évaluations."
            );
        }

        // Supprimer l'utilisateur
        userRepository.delete(user);

        // Retourner l'identifiant supprimé
        return id;
    }
}
