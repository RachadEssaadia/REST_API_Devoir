package org.example.rest_api_devoir.controller;

import org.example.rest_api_devoir.dto.ListResponse;
import org.example.rest_api_devoir.dto.ModelCreateDto;
import org.example.rest_api_devoir.dto.ModelFullDto;
import org.example.rest_api_devoir.dto.ModelPreviewDto;
import org.example.rest_api_devoir.dto.ModelUpdateDto;
import org.example.rest_api_devoir.service.ModelService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ModelController {

    private final ModelService modelService;

    public ModelController(ModelService modelService) {
        this.modelService = modelService;
    }

    // 1. Liste paginée des modèles
    @GetMapping("/models")
    public ResponseEntity<ListResponse<ModelPreviewDto>> getAllModels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return toListResponse(modelService.getAllModels(page, limit));
    }

    // Recherche avancée avec pagination, tri et filtrage
    @GetMapping("/models/search")
    public ResponseEntity<ListResponse<ModelPreviewDto>> searchModels(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int limit,

            @RequestParam(defaultValue = "publishDate") String sortBy,

            @RequestParam(defaultValue = "DESC") String direction,

            @RequestParam(required = false) String framework,

            @RequestParam(required = false) String search) {

        Page<ModelPreviewDto> result = modelService.searchModels(
                page,
                limit,
                sortBy,
                direction,
                framework,
                search
        );

        return toListResponse(result);
    }

    // 2. Consulter un modèle
    @GetMapping("/models/{id:[a-fA-F0-9-]+}")
    public ResponseEntity<ModelFullDto> getModelById(@PathVariable String id) {
        return ResponseEntity.ok(modelService.getModelById(id));
    }

    // 3. Modèles d'un utilisateur
    @GetMapping("/users/{ownerId}/models")
    public ResponseEntity<ListResponse<ModelPreviewDto>> getModelsByOwner(
            @PathVariable String ownerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return toListResponse(modelService.getModelsByOwner(ownerId, page, limit));
    }

    // 4. Modèles d'un tag
    @GetMapping("/tags/{tag}/models")
    public ResponseEntity<ListResponse<ModelPreviewDto>> getModelsByTag(
            @PathVariable String tag,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return toListResponse(modelService.getModelsByTag(tag, page, limit));
    }

    // 5. Créer un modèle
    @PostMapping("/models")
    public ResponseEntity<ModelFullDto> createModel(
            @Valid @RequestBody ModelCreateDto dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(modelService.createModel(dto));
    }

    // 6. Modifier partiellement un modèle
    @PatchMapping("/models/{id}")
    public ResponseEntity<ModelFullDto> updateModel(
            @PathVariable String id,
            @Valid @RequestBody ModelUpdateDto dto) {

        return ResponseEntity.ok(modelService.updateModel(id, dto));
    }

    // 7. Supprimer un modèle (retourne l'id)
    @DeleteMapping("/models/{id}")
    public ResponseEntity<Map<String, String>> deleteModel(@PathVariable String id) {
        return ResponseEntity.ok(Map.of("id", modelService.deleteModel(id)));
    }

    // Construction de la réponse de type List
    private ResponseEntity<ListResponse<ModelPreviewDto>> toListResponse(
            Page<ModelPreviewDto> result) {

        return ResponseEntity.ok(new ListResponse<>(
                result.getContent(),
                result.getTotalElements(),
                result.getNumber(),
                result.getSize()
        ));
    }


}