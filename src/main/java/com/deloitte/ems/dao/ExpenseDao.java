package com.deloitte.ems.dao;

import com.deloitte.ems.model.Expense;

import java.util.List;

/**
 * Data Access Object interface for {@link Expense} entity operations.
 */
public interface ExpenseDao {

    /**
     * Persists a new expense record.
     *
     * @param expense the expense to add
     * @return {@code true} if the insert succeeded
     */
    boolean addExpense(Expense expense);

    /**
     * Updates an existing expense record.
     *
     * @param expense the expense with updated values (must contain valid expenseId and userId)
     * @return {@code true} if the update succeeded
     */
    boolean updateExpense(Expense expense);

    /**
     * Deletes an expense by its primary key, scoped to the owning user.
     *
     * @param expenseId the expense to delete
     * @param userId    the owner's id (security check)
     * @return {@code true} if the delete succeeded
     */
    boolean deleteExpense(int expenseId, int userId);

    /**
     * Retrieves all expenses belonging to a user, ordered by date descending.
     *
     * @param userId the owner's id
     * @return list of expenses (may be empty)
     */
    List<Expense> getAllExpensesByUser(int userId);

    /**
     * Retrieves a single expense by its primary key.
     *
     * @param expenseId the expense id
     * @return the matching {@link Expense} or {@code null}
     */
    Expense getExpenseById(int expenseId);

    /**
     * Calculates the sum of all expense amounts for a given user.
     *
     * @param userId the owner's id
     * @return total amount (0.0 if no expenses)
     */
    double calculateTotalExpenses(int userId);
}
