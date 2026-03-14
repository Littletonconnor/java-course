package com.example.repository;

import com.example.model.User;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for User entities.
 * Abstracts data access so business logic doesn't depend on JDBC directly.
 *
 * Used in Exercise 3.
 */
public interface UserRepository {

    /**
     * Find a user by their ID.
     * @return Optional containing the user, or empty if not found
     */
    Optional<User> findById(long id);

    /**
     * Find all users.
     * @return list of all users (may be empty)
     */
    List<User> findAll();

    /**
     * Find users whose name matches the given pattern.
     * @param namePattern SQL LIKE pattern (e.g., "A%" for names starting with A)
     * @return matching users
     */
    List<User> findByNameLike(String namePattern);

    /**
     * Save a new user to the database.
     * @param user the user to save
     */
    void save(User user);

    /**
     * Update an existing user.
     * @param user the user with updated fields
     */
    void update(User user);

    /**
     * Delete a user by ID.
     * @param id the user ID to delete
     */
    void deleteById(long id);
}
