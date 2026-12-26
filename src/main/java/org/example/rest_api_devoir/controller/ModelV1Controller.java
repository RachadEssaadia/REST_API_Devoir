
package org.example.rest_api_devoir.controller;

import org.example.rest_api_devoir.dto.ListResponse;
import org.example.rest_api_devoir.dto.ModelPreviewDto;
import org.example.rest_api_devoir.service.ModelService;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/models")
public class ModelV1Controller {

    private final ModelService modelService;

    public ModelV1Controller(ModelService modelService) {
        this.modelService = modelService;
    }

    // GET /api/v1/models
    @GetMapping
    public ResponseEntity<ListResponse<ModelPreviewDto>> getAllModels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return toResponse(modelService.getAllModels(page, limit));
    }

    // GET /api/v1/models/search
    @GetMapping("/search")
    public ResponseEntity<ListResponse<ModelPreviewDto>> searchModels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "publishDate") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction,
            @RequestParam(required = false) String framework,
            @RequestParam(required = false) String search) {

        return toResponse(modelService.searchModels(
                page, limit, sortBy, direction, framework, search
        ));
    }

    private ResponseEntity<ListResponse<ModelPreviewDto>> toResponse(
            Page<ModelPreviewDto> result) {

        return ResponseEntity.ok(new ListResponse<>(
                result.getContent(),
                result.getTotalElements(),
                result.getNumber(),
                result.getSize()
        ));
    }
}
