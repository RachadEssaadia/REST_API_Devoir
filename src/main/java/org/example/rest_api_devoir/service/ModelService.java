package org.example.rest_api_devoir.service;

import org.example.rest_api_devoir.dto.ModelCreateDto;
import org.example.rest_api_devoir.dto.ModelFullDto;
import org.example.rest_api_devoir.dto.ModelPreviewDto;
import org.example.rest_api_devoir.dto.ModelUpdateDto;
import org.example.rest_api_devoir.exception.InvalidParameterException;
import org.example.rest_api_devoir.exception.ResourceNotFoundException;
import org.example.rest_api_devoir.mapper.ModelMapper;
import org.example.rest_api_devoir.model.Model;
import org.example.rest_api_devoir.model.User;
import org.example.rest_api_devoir.repository.ModelRepository;
import org.example.rest_api_devoir.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
public class ModelService {

    private final ModelRepository modelRepository;
    private final UserRepository userRepository;

    public ModelService(ModelRepository modelRepository,
                        UserRepository userRepository) {
        this.modelRepository = modelRepository;
        this.userRepository = userRepository;
    }

    // Tous les tags disponibles
    @Transactional(readOnly = true)
    public List<String> getAllTags() {
        return modelRepository.findAllDistinctTags();
    }

    // 1. Liste paginée des modèles
    @Transactional(readOnly = true)
    public Page<ModelPreviewDto> getAllModels(int page, int limit) {
        return modelRepository.findAll(createPageable(page, limit))
                .map(ModelMapper::toPreviewDto);
    }

    // Ancienne signature, conservée pour les contrôleurs de version
    @Transactional(readOnly = true)
    public Page<ModelPreviewDto> searchModels(
            int page, int limit, String sortBy, String direction,
            String framework, String search) {

        return searchModels(page, limit, sortBy, direction,
                framework, search, null, null);
    }

    // Recherche, filtrage et tri dynamique des modèles
    @Transactional(readOnly = true)
    public Page<ModelPreviewDto> searchModels(
            int page,
            int limit,
            String sortBy,
            String direction,
            String framework,
            String search,
            String metric,
            Double minValue) {

        if (page < 0 || limit < 1 || limit > 100) {
            throw new InvalidParameterException(
                    "Paramètres de pagination invalides.");
        }

        // Champs autorisés pour le tri
        List<String> allowedSortFields = List.of(
                "name",
                "publishDate",
                "framework",
                "version",
                "downloads"
        );

        if (sortBy == null || sortBy.isBlank()) {
            sortBy = "publishDate";
        }

        if (!allowedSortFields.contains(sortBy)) {
            throw new InvalidParameterException(
                    "Champ de tri non autorisé : " + sortBy);
        }

        Sort.Direction sortDirection;

        try {
            sortDirection = Sort.Direction.fromString(
                    direction == null || direction.isBlank()
                            ? "DESC"
                            : direction);
        } catch (IllegalArgumentException e) {
            throw new InvalidParameterException(
                    "Direction invalide. Utilisez ASC ou DESC.");
        }

        Pageable pageable = PageRequest.of(
                page,
                limit,
                Sort.by(sortDirection, sortBy)
        );

        // Normalisation des paramètres de recherche
        if (framework != null && framework.isBlank()) {
            framework = null;
        }

        if (search != null && search.isBlank()) {
            search = null;
        }

        if (metric != null && metric.isBlank()) {
            metric = null;
        }

        if (metric == null && minValue != null) {
            throw new InvalidParameterException(
                    "Le paramètre metric est obligatoire avec minValue.");
        }

        return modelRepository.searchModels(
                        framework,
                        search,
                        metric,
                        minValue == null ? 0.0 : minValue,
                        pageable)
                .map(ModelMapper::toPreviewDto);
    }

    // 2. Consulter un modèle
    @Transactional(readOnly = true)
    public ModelFullDto getModelById(String id) {
        return ModelMapper.toFullDto(findModel(id));
    }

    // 3. Modèles d'un utilisateur
    @Transactional(readOnly = true)
    public Page<ModelPreviewDto> getModelsByOwner(
            String ownerId, int page, int limit) {

        User owner = findUser(ownerId);

        return modelRepository.findByOwner(owner, createPageable(page, limit))
                .map(ModelMapper::toPreviewDto);
    }

    // 4. Modèles d'un tag
    @Transactional(readOnly = true)
    public Page<ModelPreviewDto> getModelsByTag(
            String tag, int page, int limit) {

        if (tag == null || tag.isBlank()) {
            throw new InvalidParameterException("Le tag est obligatoire.");
        }

        return modelRepository
                .findDistinctByTagsContaining(tag, createPageable(page, limit))
                .map(ModelMapper::toPreviewDto);
    }

    // 5. Créer un modèle
    @Transactional
    public ModelFullDto createModel(ModelCreateDto dto) {
        User owner = findUser(dto.getOwner());

        Model model = new Model();
        model.setName(dto.getName());
        model.setDescription(dto.getDescription());
        model.setFramework(dto.getFramework());
        model.setVersion(dto.getVersion());
        model.setArtifactUrl(dto.getArtifactUrl());
        model.setDownloads(0);
        model.setTags(dto.getTags() == null
                ? new HashSet<>()
                : new HashSet<>(dto.getTags()));
        model.setOwner(owner);

        return ModelMapper.toFullDto(modelRepository.save(model));
    }

    // 6. Mise à jour partielle
    @Transactional
    public ModelFullDto updateModel(String id, ModelUpdateDto dto) {
        Model model = findModel(id);

        if (dto.getName() != null) {
            model.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            model.setDescription(dto.getDescription());
        }
        if (dto.getFramework() != null) {
            model.setFramework(dto.getFramework());
        }
        if (dto.getVersion() != null) {
            model.setVersion(dto.getVersion());
        }
        if (dto.getArtifactUrl() != null) {
            model.setArtifactUrl(dto.getArtifactUrl());
        }
        if (dto.getTags() != null) {
            model.setTags(new HashSet<>(dto.getTags()));
        }

        return ModelMapper.toFullDto(modelRepository.save(model));
    }

    // 7. Supprimer un modèle
    @Transactional
    public String deleteModel(String id) {
        modelRepository.delete(findModel(id));
        return id;
    }

    private Model findModel(String id) {
        return modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "error.model.not_found", id));
    }

    private User findUser(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "error.user.not_found", id));
    }
    private Pageable createPageable(int page, int limit) {
        if (page < 0 || limit < 1 || limit > 100) {
            throw new InvalidParameterException(
                    "Paramètres de pagination invalides.");
        }
        return PageRequest.of(page, limit,
                Sort.by(Sort.Direction.DESC, "publishDate"));
    }
}