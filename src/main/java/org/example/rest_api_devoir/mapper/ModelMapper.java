
package org.example.rest_api_devoir.mapper;

import org.example.rest_api_devoir.model.Model;

import org.example.rest_api_devoir.dto.ModelPreviewDto;
import org.example.rest_api_devoir.dto.ModelFullDto;

public class ModelMapper {

    // Conversion Model vers ModelPreviewDto
    public static ModelPreviewDto toPreviewDto(Model model) {

        if (model == null) {
            return null;
        }

        return new ModelPreviewDto(
                model.getId(),
                model.getName(),
                getDescriptionPreview(model.getDescription()),
                model.getFramework(),
                model.getVersion(),
                model.getDownloads(),
                model.getTags(),
                model.getPublishDate(),
                UserMapper.toPreviewDto(model.getOwner())
        );
    }

    // Conversion Model vers ModelFullDto
    public static ModelFullDto toFullDto(Model model) {

        if (model == null) {
            return null;
        }

        return new ModelFullDto(
                model.getId(),
                model.getName(),
                model.getDescription(),
                model.getFramework(),
                model.getVersion(),
                model.getArtifactUrl(),
                model.getDownloads(),
                model.getTags(),
                model.getPublishDate(),
                UserMapper.toPreviewDto(model.getOwner())
        );
    }

    // Préparer la description pour l'aperçu
    private static String getDescriptionPreview(String description) {

        if (description == null) {
            return null;
        }

        return description.length() <= 50
                ? description
                : description.substring(0, 50);
    }
}
