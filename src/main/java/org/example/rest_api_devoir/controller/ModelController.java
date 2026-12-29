
package org.example.rest_api_devoir.controller;

import org.example.rest_api_devoir.dto.*;
import org.example.rest_api_devoir.service.ModelService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import java.util.List;
import java.util.Map;

import java.util.List;
import java.util.Map;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api")
public class ModelController {

    private final ModelService modelService;

    public ModelController(ModelService modelService) {
        this.modelService = modelService;
    }

    // GET /api/models
    @GetMapping("/models")
    public ResponseEntity<Map<String, Object>> getAllModels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<ModelPreviewDto> result =
                modelService.getAllModels(page, limit);

        List<EntityModel<ModelPreviewDto>> models =
                result.getContent().stream()
                        .map(this::addModelLinks)
                        .toList();

        CollectionModel<EntityModel<ModelPreviewDto>> collection =
                CollectionModel.of(models);

        collection.add(linkTo(methodOn(ModelController.class)
                .getAllModels(page, limit)).withSelfRel());

        if (result.hasNext()) {
            collection.add(linkTo(methodOn(ModelController.class)
                    .getAllModels(page + 1, limit)).withRel("next"));
        }

        if (result.hasPrevious()) {
            collection.add(linkTo(methodOn(ModelController.class)
                    .getAllModels(page - 1, limit)).withRel("previous"));
        }

        Map<String, Object> response = new java.util.LinkedHashMap<>();
        response.put("data", collection);
        response.put("total", result.getTotalElements());
        response.put("page", result.getNumber());
        response.put("limit", result.getSize());

        return ResponseEntity.ok(response);
    }

    // Recherche, pagination, tri et filtrage
    @GetMapping("/models/search")
    public ResponseEntity<Map<String, Object>> searchModels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "publishDate") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction,
            @RequestParam(required = false) String framework,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String metric,
            @RequestParam(required = false) Double minValue){

        Page<ModelPreviewDto> result = modelService.searchModels(
                page, limit, sortBy, direction, framework, search, metric, minValue);

        List<EntityModel<ModelPreviewDto>> models =
                result.getContent().stream()
                        .map(this::addModelLinks)
                        .toList();

        CollectionModel<EntityModel<ModelPreviewDto>> collection =
                CollectionModel.of(models);

        collection.add(linkTo(methodOn(ModelController.class)
                .searchModels(page, limit, sortBy, direction,
                        framework, search, metric, minValue)).withSelfRel());

        if (result.hasNext()) {
            collection.add(linkTo(methodOn(ModelController.class)
                    .searchModels(page + 1, limit, sortBy, direction,
                            framework, search, metric, minValue)).withRel("next"));
        }

        if (result.hasPrevious()) {
            collection.add(linkTo(methodOn(ModelController.class)
                    .searchModels(page - 1, limit, sortBy, direction,
                            framework, search, metric, minValue)).withRel("previous"));
        }

        Map<String, Object> response = new java.util.LinkedHashMap<>();
        response.put("data", collection);
        response.put("total", result.getTotalElements());
        response.put("page", result.getNumber());
        response.put("limit", result.getSize());

        return ResponseEntity.ok(response);
    }

    // GET /api/models/{id}
    @GetMapping("/models/{id:[a-fA-F0-9-]+}")
    public ResponseEntity<EntityModel<ModelFullDto>> getModelById(
            @PathVariable String id) {

        ModelFullDto dto = modelService.getModelById(id);

        EntityModel<ModelFullDto> resource = EntityModel.of(dto);

        resource.add(linkTo(methodOn(ModelController.class)
                .getModelById(id)).withSelfRel());

        resource.add(linkTo(methodOn(ModelController.class)
                .getAllModels(0, 10)).withRel("all-models"));

        resource.add(linkTo(methodOn(ModelController.class)
                .updateModel(id, null)).withRel("update"));

        resource.add(linkTo(methodOn(ModelController.class)
                .deleteModel(id)).withRel("delete"));

        return ResponseEntity.ok(resource);
    }

    // Modèles d'un utilisateur
    @GetMapping("/users/{ownerId}/models")
    public ResponseEntity<CollectionModel<EntityModel<ModelPreviewDto>>>
    getModelsByOwner(
            @PathVariable String ownerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<ModelPreviewDto> result =
                modelService.getModelsByOwner(ownerId, page, limit);

        List<EntityModel<ModelPreviewDto>> models =
                result.getContent().stream()
                        .map(this::addModelLinks)
                        .toList();

        CollectionModel<EntityModel<ModelPreviewDto>> collection =
                CollectionModel.of(models);

        collection.add(linkTo(methodOn(ModelController.class)
                .getModelsByOwner(ownerId, page, limit)).withSelfRel());

        return ResponseEntity.ok(collection);
    }

    // Modèles d'un tag
    @GetMapping("/tags/{tag}/models")
    public ResponseEntity<CollectionModel<EntityModel<ModelPreviewDto>>>
    getModelsByTag(
            @PathVariable String tag,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<ModelPreviewDto> result =
                modelService.getModelsByTag(tag, page, limit);

        List<EntityModel<ModelPreviewDto>> models =
                result.getContent().stream()
                        .map(this::addModelLinks)
                        .toList();

        CollectionModel<EntityModel<ModelPreviewDto>> collection =
                CollectionModel.of(models);

        collection.add(linkTo(methodOn(ModelController.class)
                .getModelsByTag(tag, page, limit)).withSelfRel());

        return ResponseEntity.ok(collection);
    }

    // POST /api/models
    @PostMapping("/models")
    public ResponseEntity<ModelFullDto> createModel(
            @Valid @RequestBody ModelCreateDto dto) {

        ModelFullDto created = modelService.createModel(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    // PATCH /api/models/{id}
    @PatchMapping("/models/{id}")
    public ResponseEntity<ModelFullDto> updateModel(
            @PathVariable String id,
            @Valid @RequestBody ModelUpdateDto dto) {

        return ResponseEntity.ok(modelService.updateModel(id, dto));
    }

    // DELETE /api/models/{id}
    @DeleteMapping("/models/{id}")
    public ResponseEntity<Map<String, String>> deleteModel(
            @PathVariable String id) {

        return ResponseEntity.ok(
                Map.of("id", modelService.deleteModel(id)));
    }

    // Ajouter les liens à chaque modèle
    private EntityModel<ModelPreviewDto> addModelLinks(
            ModelPreviewDto dto) {

        EntityModel<ModelPreviewDto> resource =
                EntityModel.of(dto);

        resource.add(linkTo(methodOn(ModelController.class)
                .getModelById(dto.getId())).withSelfRel());

        resource.add(linkTo(methodOn(ModelController.class)
                .getAllModels(0, 10)).withRel("all-models"));

        return resource;
    }
}
