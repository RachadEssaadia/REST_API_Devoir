
package org.example.rest_api_devoir.mapper;
import org.example.rest_api_devoir.model.User;
import org.example.rest_api_devoir.model.Location;
import org.example.rest_api_devoir.dto.UserPreviewDTO;
import org.example.rest_api_devoir.dto.UserFullDTO;
import org.example.rest_api_devoir.dto.LocationDto;

public class UserMapper {
    // Conversion User vers UserPreviewDTO
    public static UserPreviewDTO toPreviewDto(User user) {
        if (user == null) {
            return null;
        }
        return new UserPreviewDTO(
                user.getId(),
                user.getTitle(),
                user.getFirstName(),
                user.getLastName(),
                user.getPicture()
        );
    }
    // Conversion User vers UserFullDto
    public static UserFullDTO toFullDto(User user) {

        if (user == null) {
            return null;
        }
        return new UserFullDTO(
                user.getId(),
                user.getTitle(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getOrganization(),
                user.getDateOfBirth(),
                user.getRegisterDate(),
                user.getPhone(),
                user.getPicture(),
                toLocationDto(user.getLocation())
        );
    }
    // Conversion Location vers LocationDto
    public static LocationDto toLocationDto(Location location) {

        if (location == null) {
            return null;
        }
        return new LocationDto(
                location.getStreet(),
                location.getCity(),
                location.getState(),
                location.getCountry(),
                location.getTimezone()
        );
    }
}
