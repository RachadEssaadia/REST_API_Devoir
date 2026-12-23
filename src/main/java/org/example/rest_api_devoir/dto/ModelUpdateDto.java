
package org.example.rest_api_devoir.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.Set;

public class ModelUpdateDto {

    @Size(min = 3, max = 50)
    private String name;

    @Size(min = 6, max = 1000)
    private String description;

    @Pattern(regexp = "pytorch|tensorflow|sklearn|xgboost|other")
    private String framework;

    @Size(min = 1, max = 50)
    private String version;

    @Size(min = 6, max = 200)
    private String artifactUrl;

    @Size(max = 20)
    private Set<String> tags;

    public ModelUpdateDto() {
    }

    // Getters et Setters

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

    public Set<String> getTags() {
        return tags;
    }

    public void setTags(Set<String> tags) {
        this.tags = tags;
    }
}
