package com.deloitte.ems.service;

import com.deloitte.ems.model.Expense;

import java.util.List;

/**
 * Service interface defining business operations for expense management.
 */
public interface ExpenseService {

    /**
     * Adds a new expense after validation.
     *
     * @param expense the expense to add
     * @throws com.deloitte.ems.exception.InvalidDataException if required fields are missing/invalid
     */
    void addExpense(Expense expense);

    /**
     * Updates an existing expense after validation.
     *
     * @param expense the expense with updated values
     * @throws com.deloitte.ems.exception.InvalidDataException if required fields are missing/invalid
     */
    void updateExpense(Expense expense);

    /**
     * Deletes an expense owned by the specified user.
     *
     * @param expenseId the expense id
     * @param userId    the owner's id
     */
    void deleteExpense(int expenseId, int userId);

    /**
     * Returns all expenses for a user, optionally sorted.
     *
     * @param userId  the owner's id
     * @param sortBy  sort key: "type", "amount", "date", or null for default order
     * @return list of expenses
     */
    List<Expense> getAllExpensesByUser(int userId, String sortBy);

    /**
     * Returns a single expense by id.
     *
     * @param expenseId the expense id
     * @return the matching expense or {@code null}
     */
    Expense getExpenseById(int expenseId);

    /**
     * Returns the total amount spent by a user.
     *
     * @param userId the owner's id
     * @return total expense amount
     */
    double calculateTotalExpenses(int userId);
}
