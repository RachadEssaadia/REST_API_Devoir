package org.example.rest_api_devoir.repository;

import org.example.rest_api_devoir.model.Evaluation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluationRepository extends JpaRepository<Evaluation, String> {

    // Récupérer les évaluations d'un modèle avec pagination
    Page<Evaluation> findByModel_Id(String modelId, Pageable pageable);

    // Récupérer les évaluations d'un utilisateur avec pagination
    Page<Evaluation> findByAuthor_Id(String authorId, Pageable pageable);
    boolean existsByAuthor_Id(String authorId);
}