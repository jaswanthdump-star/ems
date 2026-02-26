package com.deloitte.ems.controller;

import com.deloitte.ems.exception.InvalidDataException;
import com.deloitte.ems.exception.UserNotFoundException;
import com.deloitte.ems.model.User;
import com.deloitte.ems.service.UserService;
import com.deloitte.ems.service.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Handles user login.
 * GET  → displays Login.jsp
 * POST → authenticates the user and starts a session
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService userService = new UserServiceImpl();

    /** Navigate to the login page. */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/Login.jsp").forward(req, resp);
    }

    /** Authenticate the submitted credentials. */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email    = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User user = userService.loginUser(email, password);

            // Store authenticated user in session
            HttpSession session = req.getSession();
            session.setAttribute("loggedInUser", user);

            resp.sendRedirect(req.getContextPath() + "/viewExpenses");

        } catch (UserNotFoundException | InvalidDataException e) {
            req.setAttribute("errorMessage", e.getMessage());
            req.getRequestDispatcher("/Login.jsp").forward(req, resp);
        }
    }
}
