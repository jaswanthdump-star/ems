package com.deloitte.ems.dao;

import com.deloitte.ems.model.User;

/**
 * Data Access Object interface for {@link User} entity operations.
 */
public interface UserDao {

    /**
     * Persists a new user in the database.
     *
     * @param user the user to register
     * @return {@code true} if the insert succeeded
     */
    boolean registerUser(User user);

    /**
     * Validates user credentials.
     *
     * @param email    the user's email address
     * @param password the user's plain-text password
     * @return the matching {@link User} or {@code null} if credentials are invalid
     */
    User validateUser(String email, String password);

    /**
     * Looks up a user by email address.
     *
     * @param email the email to search for
     * @return the matching {@link User} or {@code null} if not found
     */
    User findUserByEmail(String email);
}
