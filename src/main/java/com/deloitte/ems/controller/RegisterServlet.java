package com.deloitte.ems.controller;

import com.deloitte.ems.exception.InvalidDataException;
import com.deloitte.ems.exception.UserAlreadyExistException;
import com.deloitte.ems.model.User;
import com.deloitte.ems.service.UserService;
import com.deloitte.ems.service.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Handles new user registration.
 * GET  → displays Register.jsp
 * POST → creates a new user account
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserService userService = new UserServiceImpl();

    /** Navigate to the registration form. */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/Register.jsp").forward(req, resp);
    }

    /** Process the registration form submission. */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String firstName = req.getParameter("firstName");
        String lastName  = req.getParameter("lastName");
        String email     = req.getParameter("email");
        String password  = req.getParameter("password");
        String profileImg = req.getParameter("profileImg"); // optional

        User user = new User(firstName, lastName, email, password);
        user.setProfileImg(profileImg);

        try {
            userService.registerUser(user);
            // Registration successful – redirect to login with a success flag
            resp.sendRedirect(req.getContextPath() + "/login?registered=true");

        } catch (UserAlreadyExistException | InvalidDataException e) {
            req.setAttribute("errorMessage", e.getMessage());
            req.getRequestDispatcher("/Register.jsp").forward(req, resp);
        }
    }
}
