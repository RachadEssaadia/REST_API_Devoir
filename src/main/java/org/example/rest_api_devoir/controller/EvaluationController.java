
package org.example.rest_api_devoir.controller;

import org.example.rest_api_devoir.service.EvaluationService;
import org.example.rest_api_devoir.dto.EvaluationCreateDto;
import org.example.rest_api_devoir.dto.EvaluationDto;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class EvaluationController {

    private final EvaluationService evaluationService;

    // Injection par constructeur
    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    // Préparer une réponse paginée
    private Map<String, Object> toListResponse(
            Page<EvaluationDto> result) {

        return Map.of(
                "data", result.getContent(),
                "total", result.getTotalElements(),
                "page", result.getNumber(),
                "limit", result.getSize()
        );
    }

    // 1. Liste de toutes les évaluations
    // GET /evaluations?page=0&limit=10
    @GetMapping("/evaluations")
    public ResponseEntity<Map<String, Object>> getAllEvaluations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<EvaluationDto> result =
                evaluationService.getAllEvaluations(page, limit);

        return ResponseEntity.ok(toListResponse(result));
    }

    // 2. Liste des évaluations d'un modèle
    // GET /models/{modelId}/evaluations
    @GetMapping("/models/{modelId}/evaluations")
    public ResponseEntity<Map<String, Object>> getEvaluationsByModel(
            @PathVariable String modelId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<EvaluationDto> result =
                evaluationService.getEvaluationsByModel(
                        modelId, page, limit
                );

        return ResponseEntity.ok(toListResponse(result));
    }

    // 3. Liste des évaluations d'un utilisateur
    // GET /users/{authorId}/evaluations
    @GetMapping("/users/{authorId}/evaluations")
    public ResponseEntity<Map<String, Object>> getEvaluationsByAuthor(
            @PathVariable String authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<EvaluationDto> result =
                evaluationService.getEvaluationsByAuthor(
                        authorId, page, limit
                );

        return ResponseEntity.ok(toListResponse(result));
    }

    // 4. Création d'une évaluation
    // POST /evaluations
    @PostMapping("/evaluations")
    public ResponseEntity<EvaluationDto> createEvaluation(
            @Valid @RequestBody EvaluationCreateDto dto) {

        EvaluationDto created =
                evaluationService.createEvaluation(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    // 5. Suppression d'une évaluation
    // DELETE /evaluations/{id}
    @DeleteMapping("/evaluations/{id}")
    public ResponseEntity<Map<String, String>> deleteEvaluation(
            @PathVariable String id) {

        String deletedId =
                evaluationService.deleteEvaluation(id);

        return ResponseEntity.ok(
                Map.of("id", deletedId)
        );
    }
}
