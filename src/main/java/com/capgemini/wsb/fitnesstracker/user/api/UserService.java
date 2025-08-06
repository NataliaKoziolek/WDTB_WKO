package com.capgemini.wsb.fitnesstracker.user.api;

import java.util.List;
import java.util.Optional;

/**
 * Interface (API) for modifying operations on {@link User} entities through the API.
 * Implementing classes are responsible for executing changes within a database transaction, whether by continuing an existing transaction or creating a new one if required.
 */
public interface UserService {

    User createUser(User user);
    void deleteUser(Long userId);
    User updateUser(Long userId, User updatedUser);
    List<User> findUsersByAgeGreaterThan(int age);
    Optional<User> findUserByEmailIgnoreCase(String email);
    Optional<User> findUserByFirstNameAndLastName(String firstName, String lastName);
}
