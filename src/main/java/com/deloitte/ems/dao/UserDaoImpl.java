package com.deloitte.ems.dao;

import com.deloitte.ems.model.User;
import com.deloitte.ems.util.DBConnection;
import com.deloitte.ems.util.UserQueryMapper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * JDBC implementation of {@link UserDao}.
 * All statements use {@link PreparedStatement} and try-with-resources for safety.
 */
public class UserDaoImpl implements UserDao {

    // -------------------------------------------------------
    // registerUser
    // -------------------------------------------------------

    @Override
    public boolean registerUser(User user) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(UserQueryMapper.REGISTER_USER_QUERY)) {

            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPassword());
            ps.setString(5, user.getProfileImg());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error registering user: " + e.getMessage(), e);
        }
    }

    // -------------------------------------------------------
    // validateUser
    // -------------------------------------------------------

    @Override
    public User validateUser(String email, String password) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(UserQueryMapper.VALIDATE_USER_QUERY)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error validating user: " + e.getMessage(), e);
        }
        return null;
    }

    // -------------------------------------------------------
    // findUserByEmail
    // -------------------------------------------------------

    @Override
    public User findUserByEmail(String email) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(UserQueryMapper.FIND_USER_BY_EMAIL)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding user by email: " + e.getMessage(), e);
        }
        return null;
    }

    // -------------------------------------------------------
    // Helper
    // -------------------------------------------------------

    /** Maps a single ResultSet row to a {@link User} instance. */
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setFirstName(rs.getString("first_name"));
        user.setLastName(rs.getString("last_name"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));
        user.setProfileImg(rs.getString("profile_img"));
        return user;
    }
}
