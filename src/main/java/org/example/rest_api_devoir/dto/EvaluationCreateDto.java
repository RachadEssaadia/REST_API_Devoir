
package org.example.rest_api_devoir.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EvaluationCreateDto {

    @NotBlank
    @Pattern(regexp = "accuracy|f1|auc|rmse|mae")
    private String metric;

    @NotNull
    @DecimalMin("0.0")
    private Double value;

    @NotBlank
    @Size(min = 2, max = 100)
    private String datasetName;

    @NotBlank
    @Size(min = 2, max = 500)
    private String comment;

    @NotBlank
    private String author;

    @NotBlank
    private String model;

    public EvaluationCreateDto() {
    }

    // Getters et Setters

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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
