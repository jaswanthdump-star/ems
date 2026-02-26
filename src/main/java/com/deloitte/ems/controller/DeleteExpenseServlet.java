package com.deloitte.ems.controller;

import com.deloitte.ems.model.User;
import com.deloitte.ems.service.ExpenseService;
import com.deloitte.ems.service.ExpenseServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Handles deletion of an expense.
 * GET → deletes the specified expense and redirects to the expense list.
 */
@WebServlet("/deleteExpense")
public class DeleteExpenseServlet extends HttpServlet {

    private final ExpenseService expenseService = new ExpenseServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session guard
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/Login.jsp");
            return;
        }

        String expenseIdParam = req.getParameter("expenseId");
        if (expenseIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/viewExpenses");
            return;
        }

        User loggedInUser = (User) session.getAttribute("loggedInUser");
        int  expenseId    = Integer.parseInt(expenseIdParam);

        try {
            expenseService.deleteExpense(expenseId, loggedInUser.getUserId());
        } catch (RuntimeException e) {
            // Log error; redirect regardless to keep UX clean
            req.getSession().setAttribute("deleteError", e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/viewExpenses");
    }
}
