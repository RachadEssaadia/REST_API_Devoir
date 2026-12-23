
package org.example.rest_api_devoir.service;

import org.example.rest_api_devoir.model.Evaluation;
import org.example.rest_api_devoir.model.Model;
import org.example.rest_api_devoir.model.User;

import org.example.rest_api_devoir.repository.EvaluationRepository;
import org.example.rest_api_devoir.repository.ModelRepository;
import org.example.rest_api_devoir.repository.UserRepository;

import org.example.rest_api_devoir.dto.EvaluationCreateDto;
import org.example.rest_api_devoir.dto.EvaluationDto;
import org.example.rest_api_devoir.mapper.EvaluationMapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final UserRepository userRepository;
    private final ModelRepository modelRepository;

    // Injection par constructeur
    public EvaluationService(
            EvaluationRepository evaluationRepository,
            UserRepository userRepository,
            ModelRepository modelRepository) {

        this.evaluationRepository = evaluationRepository;
        this.userRepository = userRepository;
        this.modelRepository = modelRepository;
    }

    // Vérification des paramètres de pagination
    private Pageable createPageable(int page, int limit) {

        if (page < 0 || limit < 1 || limit > 100) {
            throw new IllegalArgumentException(
                    "Paramètres de pagination invalides."
            );
        }

        return PageRequest.of(
                page,
                limit,
                Sort.by(Sort.Direction.DESC, "publishDate")
        );
    }

    // 1. Liste de toutes les évaluations
    @Transactional(readOnly = true)
    public Page<EvaluationDto> getAllEvaluations(
            int page, int limit) {

        Pageable pageable = createPageable(page, limit);

        return evaluationRepository.findAll(pageable)
                .map(EvaluationMapper::toDto);
    }

    // 2. Liste des évaluations d'un modèle
    @Transactional(readOnly = true)
    public Page<EvaluationDto> getEvaluationsByModel(
            String modelId, int page, int limit) {

        if (!modelRepository.existsById(modelId)) {
            throw new RuntimeException(
                    "Modèle introuvable : " + modelId
            );
        }

        Pageable pageable = createPageable(page, limit);

        return evaluationRepository.findByModel_Id(
                modelId, pageable
        ).map(EvaluationMapper::toDto);
    }

    // 3. Liste des évaluations d'un utilisateur
    @Transactional(readOnly = true)
    public Page<EvaluationDto> getEvaluationsByAuthor(
            String authorId, int page, int limit) {

        if (!userRepository.existsById(authorId)) {
            throw new RuntimeException(
                    "Utilisateur introuvable : " + authorId
            );
        }

        Pageable pageable = createPageable(page, limit);

        return evaluationRepository.findByAuthor_Id(
                authorId, pageable
        ).map(EvaluationMapper::toDto);
    }

    // 4. Création d'une évaluation
    public EvaluationDto createEvaluation(
            EvaluationCreateDto dto) {

        // Vérifier la valeur selon la métrique
        String metric = dto.getMetric();
        Double value = dto.getValue();

        if (value == null || value < 0) {
            throw new IllegalArgumentException(
                    "La valeur doit être positive ou nulle."
            );
        }

        if ((metric.equals("accuracy")
                || metric.equals("f1")
                || metric.equals("auc"))
                && value > 1) {

            throw new IllegalArgumentException(
                    "Cette métrique doit avoir une valeur entre 0 et 1."
            );
        }

        // Récupérer l'auteur
        User author = userRepository.findById(dto.getAuthor())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Utilisateur introuvable : " + dto.getAuthor()
                        )
                );

        // Récupérer le modèle
        Model model = modelRepository.findById(dto.getModel())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Modèle introuvable : " + dto.getModel()
                        )
                );

        // Créer l'entité Evaluation
        Evaluation evaluation = new Evaluation();

        evaluation.setMetric(metric);
        evaluation.setValue(value);
        evaluation.setDatasetName(dto.getDatasetName());
        evaluation.setComment(dto.getComment());
        evaluation.setAuthor(author);
        evaluation.setModel(model);

        // Enregistrer
        Evaluation savedEvaluation =
                evaluationRepository.save(evaluation);

        // Retourner le DTO
        return EvaluationMapper.toDto(savedEvaluation);
    }

    // 5. Suppression d'une évaluation
    public String deleteEvaluation(String id) {

        Evaluation evaluation = evaluationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Évaluation introuvable : " + id
                        )
                );

        evaluationRepository.delete(evaluation);

        return id;
    }
}
