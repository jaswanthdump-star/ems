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
 * Handles adding a new expense.
 * GET  → shows AddNewExpenseForm.jsp
 * POST → saves the expense and redirects to the expense list
 */
@WebServlet("/addExpense")
public class AddNewExpenseServlet extends HttpServlet {

    private final ExpenseService expenseService = new ExpenseServiceImpl();

    /** Display the Add Expense form. */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session guard
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/Login.jsp");
            return;
        }

        // Expose enum values so JSTL can build the type dropdown
        req.setAttribute("expenseTypes", ExpenseType.values());
        req.getRequestDispatcher("/AddNewExpenseForm.jsp").forward(req, resp);
    }

    /** Process the submitted expense form. */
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
            expenseService.addExpense(expense);
            resp.sendRedirect(req.getContextPath() + "/viewExpenses");

        } catch (InvalidDataException | IllegalArgumentException e) {
            req.setAttribute("errorMessage",  e.getMessage());
            req.setAttribute("expenseTypes",  ExpenseType.values());
            req.getRequestDispatcher("/AddNewExpenseForm.jsp").forward(req, resp);
        }
    }

    // -------------------------------------------------------
    // Helper
    // -------------------------------------------------------

    private Expense buildExpenseFromRequest(HttpServletRequest req, int userId) {
        String typeStr      = req.getParameter("type");
        String title        = req.getParameter("title");
        String description  = req.getParameter("description");
        String amountStr    = req.getParameter("amount");
        String dateStr      = req.getParameter("date");

        if (typeStr == null || title == null || amountStr == null || dateStr == null) {
            throw new InvalidDataException("All required fields must be provided.");
        }

        Expense expense = new Expense();
        expense.setType(ExpenseType.valueOf(typeStr));
        expense.setTitle(title.trim());
        expense.setDescription(description != null ? description.trim() : "");
        expense.setAmount(Double.parseDouble(amountStr));
        expense.setDate(LocalDate.parse(dateStr));
        expense.setUserId(userId);
        return expense;
    }
}
