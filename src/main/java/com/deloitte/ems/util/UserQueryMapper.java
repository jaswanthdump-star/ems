package com.deloitte.ems.util;

/**
 * Centralized repository of all SQL queries related to the {@code user} table.
 * Using constants keeps SQL out of DAO implementations and eases maintenance.
 */
public final class UserQueryMapper {

    private UserQueryMapper() {}

    /** Insert a new user record. */
    public static final String REGISTER_USER_QUERY =
            "INSERT INTO user (first_name, last_name, email, password, profile_img) " +
            "VALUES (?, ?, ?, ?, ?)";

    /** Validate credentials – returns the user row if email/password match. */
    public static final String VALIDATE_USER_QUERY =
            "SELECT * FROM user WHERE email = ? AND password = ?";

    /** Fetch a user record by email address. */
    public static final String FIND_USER_BY_EMAIL =
            "SELECT * FROM user WHERE email = ?";
}
