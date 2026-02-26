package com.deloitte.ems.controller;

import com.deloitte.ems.model.Expense;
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
import java.util.List;

/**
 * Loads and displays all expenses for the logged-in user.
 * Supports sorting via a query parameter.
 * GET → renders ViewExpense.jsp
 */
@WebServlet("/viewExpenses")
public class ViewExpenseServlet extends HttpServlet {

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

        User loggedInUser = (User) session.getAttribute("loggedInUser");
        int  userId       = loggedInUser.getUserId();

        // Optional sort parameter from the dropdown
        String sortBy = req.getParameter("sortBy");

        List<Expense> expenses = expenseService.getAllExpensesByUser(userId, sortBy);
        double        total    = expenseService.calculateTotalExpenses(userId);

        req.setAttribute("expenses", expenses);
        req.setAttribute("total",    total);
        req.setAttribute("sortBy",   sortBy);

        req.getRequestDispatcher("/ViewExpense.jsp").forward(req, resp);
    }
}
