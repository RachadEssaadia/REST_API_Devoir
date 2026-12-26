
package org.example.rest_api_devoir.repository;

import org.example.rest_api_devoir.model.Model;
import org.example.rest_api_devoir.model.User;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ModelRepository extends JpaRepository<Model, String> {

    Page<Model> findByOwner(User owner, Pageable pageable);

    Page<Model> findByOwnerId(String ownerId, Pageable pageable);

    Page<Model> findByTagsContaining(String tag, Pageable pageable);

    Page<Model> findDistinctByTagsContaining(
            String tag,
            Pageable pageable
    );

    boolean existsByOwner_Id(String ownerId);

    @Query("SELECT DISTINCT t FROM Model m JOIN m.tags t ORDER BY t")
    List<String> findAllDistinctTags();

    // Recherche par framework et/ou texte
    @Query("""
        SELECT m FROM Model m
        WHERE (:framework IS NULL OR m.framework = :framework)
        AND (
            :search IS NULL
            OR LOWER(m.name) LIKE LOWER(CONCAT('%', :search, '%'))
            OR LOWER(m.description) LIKE LOWER(CONCAT('%', :search, '%'))
        )
    """)
    Page<Model> searchModels(
            @Param("framework") String framework,
            @Param("search") String search,
            Pageable pageable
    );
}
