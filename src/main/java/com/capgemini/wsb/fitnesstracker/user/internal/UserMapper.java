package com.capgemini.wsb.fitnesstracker.user.internal;

import com.capgemini.wsb.fitnesstracker.user.api.User;
import org.springframework.stereotype.Component;

/**
 * Mapper class responsible for mapping between User entities and DTOs.
 */

@Component
class UserMapper {

    /**
     * Maps a User entity to a UserDto.
     *
     * @param user the User entity to map
     * @return the corresponding UserDto
     *
     */
    UserDto toDto(User user) {
        return new UserDto(user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getBirthdate(),
                user.getEmail());
    }

    /**
     * Maps a UserDto to a User entity.
     *
     * @param userDto the UserDto to map
     * @return the corresponding User entity
     *
     */
    User toEntity(UserDto userDto) {
        return new User(
                userDto.firstName(),
                userDto.lastName(),
                userDto.birthdate(),
                userDto.email());
    }

    /**
     * Maps a User entity to a simplified UserSimpleDto.
     *
     * @param user the User entity to map
     * @return the corresponding UserSimpleDto
     *
     */
    public UserSimpleDto toSimpleDto(User user) {
        return new UserSimpleDto(user.getId(),
                user.getFirstName(),
                user.getLastName());
    }

}
