package com.deloitte.ems.service;

import com.deloitte.ems.dao.ExpenseDao;
import com.deloitte.ems.dao.ExpenseDaoImpl;
import com.deloitte.ems.exception.InvalidDataException;
import com.deloitte.ems.model.Expense;
import com.deloitte.ems.util.ExpenseSorter;

import java.util.List;

/**
 * Business-logic implementation of {@link ExpenseService}.
 * Validates inputs, applies sorting, and delegates persistence to {@link ExpenseDao}.
 */
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseDao expenseDao;

    public ExpenseServiceImpl() {
        this.expenseDao = new ExpenseDaoImpl();
    }

    // Constructor for dependency injection / testing
    public ExpenseServiceImpl(ExpenseDao expenseDao) {
        this.expenseDao = expenseDao;
    }

    // -------------------------------------------------------
    // addExpense
    // -------------------------------------------------------

    @Override
    public void addExpense(Expense expense) {
        validateExpense(expense);
        boolean success = expenseDao.addExpense(expense);
        if (!success) {
            throw new RuntimeException("Failed to save expense due to a database error.");
        }
    }

    // -------------------------------------------------------
    // updateExpense
    // -------------------------------------------------------

    @Override
    public void updateExpense(Expense expense) {
        validateExpense(expense);
        boolean success = expenseDao.updateExpense(expense);
        if (!success) {
            throw new RuntimeException("Failed to update expense. Expense may not exist or you do not own it.");
        }
    }

    // -------------------------------------------------------
    // deleteExpense
    // -------------------------------------------------------

    @Override
    public void deleteExpense(int expenseId, int userId) {
        boolean success = expenseDao.deleteExpense(expenseId, userId);
        if (!success) {
            throw new RuntimeException("Failed to delete expense. Expense may not exist or you do not own it.");
        }
    }

    // -------------------------------------------------------
    // getAllExpensesByUser
    // -------------------------------------------------------

    @Override
    public List<Expense> getAllExpensesByUser(int userId, String sortBy) {
        List<Expense> expenses = expenseDao.getAllExpensesByUser(userId);

        if (sortBy != null) {
            switch (sortBy.toLowerCase()) {
                case "type":
                    return ExpenseSorter.sortByType(expenses);
                case "amount":
                    return ExpenseSorter.sortByAmount(expenses);
                case "date":
                    return ExpenseSorter.sortByDate(expenses);
                default:
                    break;
            }
        }
        return expenses;
    }

    // -------------------------------------------------------
    // getExpenseById
    // -------------------------------------------------------

    @Override
    public Expense getExpenseById(int expenseId) {
        return expenseDao.getExpenseById(expenseId);
    }

    // -------------------------------------------------------
    // calculateTotalExpenses
    // -------------------------------------------------------

    @Override
    public double calculateTotalExpenses(int userId) {
        return expenseDao.calculateTotalExpenses(userId);
    }

    // -------------------------------------------------------
    // Helpers
    // -------------------------------------------------------

    /** Validates that all required expense fields are present and sane. */
    private void validateExpense(Expense expense) {
        if (expense.getType() == null) {
            throw new InvalidDataException("Expense type is required.");
        }
        if (isBlank(expense.getTitle())) {
            throw new InvalidDataException("Expense title is required.");
        }
        if (expense.getAmount() <= 0) {
            throw new InvalidDataException("Expense amount must be greater than zero.");
        }
        if (expense.getDate() == null) {
            throw new InvalidDataException("Expense date is required.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
