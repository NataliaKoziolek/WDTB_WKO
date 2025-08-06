package com.capgemini.wsb.fitnesstracker.user.internal;

import com.capgemini.wsb.fitnesstracker.user.api.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Query searching users by email address. It matches by exact match.
     *
     * @param email email of the user to search
     * @return {@link Optional} containing found user or {@link Optional#empty()} if none matched
     */
    default Optional<User> findByEmail(String email) {
        return findAll().stream()
                .filter(user -> Objects.equals(user.getEmail(), email))
                .findFirst();
    }

    /**
     * Finds users whose birthdate is before the specified date.
     *
     * @param birthdate the date to compare with
     * @return list of users whose birthdate is before the specified date
     */
    List<User> findByBirthdateBefore(LocalDate birthdate);

    /**
     * Finds a user by email - ignoring case.
     *
     * @param email the email to search for
     * @return the user with the specified email, ignoring case
     */
    Optional<User> findByEmailIgnoreCase(String email);

    /**
     *
     * @param firstName the first name of the user
     * @param lastName the last name of the user
     * @return an {@link Optional} containing the user with the specified first and last name , or {@link Optional#empty()} if not found
     */
    Optional<User> findByFirstNameAndLastName(String firstName, String lastName);

    /**
     * Finds users by searching for a fragment of their first name or last name.
     *
     * @param fragment the fragment to search for
     * @return list of users matching the fragment in their first name or last name
     */
    @Query("SELECT u.id, u.email FROM User u WHERE LOWER(u.firstName) LIKE %:fragment% OR LOWER(u.lastName) LIKE %:fragment%")
    List<User> findByFragmentIgnoreCase(String fragment);
}
