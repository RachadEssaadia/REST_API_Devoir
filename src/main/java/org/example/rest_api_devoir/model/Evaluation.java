
package org.example.rest_api_devoir.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.persistence.Column;

@Entity
@Table(name = "evaluations")
public class Evaluation {

    @Id
    private String id;

    @NotBlank
    @Pattern(regexp = "accuracy|f1|auc|rmse|mae")
    @Column(nullable = false)
    private String metric;

    @DecimalMin("0.0")
    @Column(name = "evaluation_value")
    private Double value;


    @NotBlank
    @Size(min = 2, max = 100)
    @Column(nullable = false)
    private String datasetName;

    @NotBlank
    @Size(min = 2, max = 500)
    @Column(length = 500)
    private String comment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "model_id", nullable = false)
    private Model model;

    private LocalDateTime publishDate;

    // Constructeur vide obligatoire pour JPA
    public Evaluation() {
    }

    // Génération automatique de l'identifiant et de la date
    @PrePersist
    public void prePersist() {
        if (id == null) {
            id = UUID.randomUUID().toString();
        }

        if (publishDate == null) {
            publishDate = LocalDateTime.now();
        }
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMetric() {
        return metric;
    }

    public void setMetric(String metric) {
        this.metric = metric;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public void setDatasetName(String datasetName) {
        this.datasetName = datasetName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public LocalDateTime getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
    }
}
