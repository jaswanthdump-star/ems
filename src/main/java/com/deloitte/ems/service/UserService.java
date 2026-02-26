package com.deloitte.ems.service;

import com.deloitte.ems.model.User;

/**
 * Service interface defining business operations for user management.
 */
public interface UserService {

    /**
     * Registers a new user after validating input and checking uniqueness.
     *
     * @param user the user to register
     * @throws com.deloitte.ems.exception.UserAlreadyExistException if the email is already taken
     * @throws com.deloitte.ems.exception.InvalidDataException if required fields are missing/invalid
     */
    void registerUser(User user);

    /**
     * Authenticates a user by email and password.
     *
     * @param email    the user's email
     * @param password the user's password
     * @return the authenticated {@link User}
     * @throws com.deloitte.ems.exception.UserNotFoundException if credentials do not match any user
     * @throws com.deloitte.ems.exception.InvalidDataException if email or password are blank
     */
    User loginUser(String email, String password);
}
