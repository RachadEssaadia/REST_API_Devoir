
package org.example.rest_api_devoir.dto;

import java.time.LocalDateTime;
import java.util.Set;

public class ModelPreviewDto {

    private String id;
    private String name;
    private String description;
    private String framework;
    private String version;
    private Integer downloads;
    private Set<String> tags;
    private LocalDateTime publishDate;
    private UserPreviewDTO owner;

    public ModelPreviewDto() {
    }

    public ModelPreviewDto(String id, String name, String description,
                           String framework, String version, Integer downloads,
                           Set<String> tags, LocalDateTime publishDate,
                           UserPreviewDTO owner) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.framework = framework;
        this.version = version;
        this.downloads = downloads;
        this.tags = tags;
        this.publishDate = publishDate;
        this.owner = owner;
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

    public UserPreviewDTO getOwner() {
        return owner;
    }

    public void setOwner(UserPreviewDTO owner) {
        this.owner = owner;
    }
}
