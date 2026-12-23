
package org.example.rest_api_devoir.mapper;

import org.example.rest_api_devoir.model.Evaluation;
import org.example.rest_api_devoir.dto.EvaluationDto;

public class EvaluationMapper {

    // Conversion Evaluation vers EvaluationDto
    public static EvaluationDto toDto(Evaluation evaluation) {

        if (evaluation == null) {
            return null;
        }

        return new EvaluationDto(
                evaluation.getId(),
                evaluation.getMetric(),
                evaluation.getValue(),
                evaluation.getDatasetName(),
                evaluation.getComment(),
                UserMapper.toPreviewDto(evaluation.getAuthor()),
                evaluation.getModel().getId(),
                evaluation.getPublishDate()
        );
    }
}
