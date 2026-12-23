package org.example.rest_api_devoir.controller;

import org.example.rest_api_devoir.service.ModelService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final ModelService modelService;

    public TagController(ModelService modelService) {
        this.modelService = modelService;
    }

    // GET : Récupérer tous les tags disponibles
    @GetMapping
    public List<String> getAllTags() {
        return modelService.getAllTags();
    }
}