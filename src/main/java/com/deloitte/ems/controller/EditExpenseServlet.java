package com.deloitte.ems.controller;

import com.deloitte.ems.exception.InvalidDataException;
import com.deloitte.ems.model.Expense;
import com.deloitte.ems.model.ExpenseType;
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
import java.time.LocalDate;

/**
 * Handles editing an existing expense.
 * GET  → loads the expense and shows EditExpenseForm.jsp
 * POST → applies the changes and redirects to the expense list
 */
@WebServlet("/editExpense")
public class EditExpenseServlet extends HttpServlet {

    private final ExpenseService expenseService = new ExpenseServiceImpl();

    /** Load expense data and display the edit form. */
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

        int     expenseId = Integer.parseInt(expenseIdParam);
        Expense expense   = expenseService.getExpenseById(expenseId);

        if (expense == null) {
            resp.sendRedirect(req.getContextPath() + "/viewExpenses");
            return;
        }

        req.setAttribute("expense",      expense);
        req.setAttribute("expenseTypes", ExpenseType.values());
        req.getRequestDispatcher("/EditExpenseForm.jsp").forward(req, resp);
    }

    /** Save the edited expense. */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session guard
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/Login.jsp");
            return;
        }

        User loggedInUser = (User) session.getAttribute("loggedInUser");

        try {
            Expense expense = buildExpenseFromRequest(req, loggedInUser.getUserId());
            expenseService.updateExpense(expense);
            resp.sendRedirect(req.getContextPath() + "/viewExpenses");

        } catch (InvalidDataException | IllegalArgumentException e) {
            req.setAttribute("errorMessage",  e.getMessage());
            req.setAttribute("expenseTypes",  ExpenseType.values());
            req.getRequestDispatcher("/EditExpenseForm.jsp").forward(req, resp);
        }
    }

    // -------------------------------------------------------
    // Helper
    // -------------------------------------------------------

    private Expense buildExpenseFromRequest(HttpServletRequest req, int userId) {
        int    expenseId   = Integer.parseInt(req.getParameter("expenseId"));
        String typeStr     = req.getParameter("type");
        String title       = req.getParameter("title");
        String description = req.getParameter("description");
        double amount      = Double.parseDouble(req.getParameter("amount"));
        LocalDate date     = LocalDate.parse(req.getParameter("date"));

        Expense expense = new Expense();
        expense.setExpenseId(expenseId);
        expense.setType(ExpenseType.valueOf(typeStr));
        expense.setTitle(title.trim());
        expense.setDescription(description != null ? description.trim() : "");
        expense.setAmount(amount);
        expense.setDate(date);
        expense.setUserId(userId);
        return expense;
    }
}
