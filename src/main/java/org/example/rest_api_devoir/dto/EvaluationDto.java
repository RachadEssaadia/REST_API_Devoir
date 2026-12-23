
package org.example.rest_api_devoir.dto;

import java.time.LocalDateTime;

public class EvaluationDto {

    private String id;
    private String metric;
    private Double value;
    private String datasetName;
    private String comment;
    private UserPreviewDTO author;
    private String model;
    private LocalDateTime publishDate;

    public EvaluationDto() {
    }

    public EvaluationDto(
            String id,
            String metric,
            Double value,
            String datasetName,
            String comment,
            UserPreviewDTO author,
            String model,
            LocalDateTime publishDate) {

        this.id = id;
        this.metric = metric;
        this.value = value;
        this.datasetName = datasetName;
        this.comment = comment;
        this.author = author;
        this.model = model;
        this.publishDate = publishDate;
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

    public UserPreviewDTO getAuthor() {
        return author;
    }

    public void setAuthor(UserPreviewDTO author) {
        this.author = author;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public LocalDateTime getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
    }
}
