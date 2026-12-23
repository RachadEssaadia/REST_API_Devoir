
package org.example.rest_api_devoir.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "models")
public class Model {

    @Id
    private String id;

    @NotBlank
    @Size(min = 3, max = 50)
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Size(min = 6, max = 1000)
    @Column(length = 1000)
    private String description;

    @NotBlank
    @Pattern(regexp = "pytorch|tensorflow|sklearn|xgboost|other")
    @Column(nullable = false)
    private String framework;

    @NotBlank
    @Column(nullable = false)
    private String version;

    private String artifactUrl;

    private Integer downloads = 0;

    @ElementCollection
    @CollectionTable(
            name = "model_tags",
            joinColumns = @JoinColumn(name = "model_id")
    )
    @Column(name = "tag")
    private Set<String> tags = new HashSet<>();

    private LocalDateTime publishDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    // Constructeur vide obligatoire pour JPA
    public Model() {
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

        if (downloads == null) {
            downloads = 0;
        }
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFramework() {
        return framework;
    }

    public void setFramework(String framework) {
        this.framework = framework;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getArtifactUrl() {
        return artifactUrl;
    }

    public void setArtifactUrl(String artifactUrl) {
        this.artifactUrl = artifactUrl;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public void setDownloads(Integer downloads) {
        this.downloads = downloads;
    }

    public Set<String> getTags() {
        return tags;
    }

    public void setTags(Set<String> tags) {
        this.tags = tags;
    }

    public LocalDateTime getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
}
