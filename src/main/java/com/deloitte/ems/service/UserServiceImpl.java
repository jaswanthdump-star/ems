package com.deloitte.ems.service;

import com.deloitte.ems.dao.UserDao;
import com.deloitte.ems.dao.UserDaoImpl;
import com.deloitte.ems.exception.InvalidDataException;
import com.deloitte.ems.exception.UserAlreadyExistException;
import com.deloitte.ems.exception.UserNotFoundException;
import com.deloitte.ems.model.User;

/**
 * Business-logic implementation of {@link UserService}.
 * Validates inputs and delegates persistence to {@link UserDao}.
 */
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl() {
        this.userDao = new UserDaoImpl();
    }

    // Constructor for dependency injection / testing
    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    // -------------------------------------------------------
    // registerUser
    // -------------------------------------------------------

    @Override
    public void registerUser(User user) {
        // Validate required fields
        if (isBlank(user.getFirstName()) || isBlank(user.getLastName())
                || isBlank(user.getEmail()) || isBlank(user.getPassword())) {
            throw new InvalidDataException("All fields (first name, last name, email, password) are required.");
        }

        if (!isValidEmail(user.getEmail())) {
            throw new InvalidDataException("Provided email address is not valid: " + user.getEmail());
        }

        // Check for duplicate email
        User existing = userDao.findUserByEmail(user.getEmail());
        if (existing != null) {
            throw new UserAlreadyExistException(
                    "An account with email '" + user.getEmail() + "' already exists.");
        }

        boolean success = userDao.registerUser(user);
        if (!success) {
            throw new RuntimeException("User registration failed due to a database error.");
        }
    }

    // -------------------------------------------------------
    // loginUser
    // -------------------------------------------------------

    @Override
    public User loginUser(String email, String password) {
        if (isBlank(email) || isBlank(password)) {
            throw new InvalidDataException("Email and password must not be empty.");
        }

        User user = userDao.validateUser(email, password);
        if (user == null) {
            throw new UserNotFoundException("Invalid email or password. Please try again.");
        }

        return user;
    }

    // -------------------------------------------------------
    // Helpers
    // -------------------------------------------------------

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private boolean isValidEmail(String email) {
        // Basic email pattern check
        return email.matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$");
    }
}
