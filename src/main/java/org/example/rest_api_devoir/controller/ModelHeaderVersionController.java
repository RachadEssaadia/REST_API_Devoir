
package org.example.rest_api_devoir.controller;

import org.example.rest_api_devoir.dto.ListResponse;
import org.example.rest_api_devoir.dto.ModelPreviewDto;
import org.example.rest_api_devoir.service.ModelService;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/models")
public class ModelHeaderVersionController {

    private final ModelService modelService;

    public ModelHeaderVersionController(ModelService modelService) {
        this.modelService = modelService;
    }

    // Version déterminée par X-API-Version

    @GetMapping(headers = "X-API-Version=1")
    public ResponseEntity<ListResponse<ModelPreviewDto>> getAllModelsV1(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return toResponse(modelService.getAllModels(page, limit));
    }

    @GetMapping(value = "/search", headers = "X-API-Version=1")
    public ResponseEntity<ListResponse<ModelPreviewDto>> searchModelsV1(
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

    @GetMapping(headers = "X-API-Version=2")
    public ResponseEntity<ListResponse<ModelPreviewDto>> getAllModelsV2(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return toResponse(modelService.getAllModels(page, limit));
    }

    @GetMapping(value = "/search", headers = "X-API-Version=2")
    public ResponseEntity<ListResponse<ModelPreviewDto>> searchModelsV2(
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
