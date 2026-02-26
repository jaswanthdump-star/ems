package com.deloitte.ems.util;

/**
 * Centralized repository of all SQL queries related to the {@code expense} table.
 */
public final class ExpenseQueryMapper {

    private ExpenseQueryMapper() {}

    /** Insert a new expense record. */
    public static final String ADD_NEW_EXPENSE_QUERY =
            "INSERT INTO expense (type, title, description, amount, date, user_id) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

    /** Update an existing expense record by its primary key. */
    public static final String UPDATE_EXPENSE_QUERY =
            "UPDATE expense SET type = ?, title = ?, description = ?, amount = ?, date = ? " +
            "WHERE expense_id = ? AND user_id = ?";

    /** Delete an expense by primary key and owner. */
    public static final String DELETE_EXPENSE_QUERY =
            "DELETE FROM expense WHERE expense_id = ? AND user_id = ?";

    /** Retrieve all expenses belonging to a given user. */
    public static final String GET_ALL_EXPENSES_BY_USER =
            "SELECT * FROM expense WHERE user_id = ? ORDER BY date DESC";

    /** Retrieve a single expense by its primary key. */
    public static final String GET_EXPENSE_BY_ID =
            "SELECT * FROM expense WHERE expense_id = ?";

    /** Calculate the sum of all expense amounts for a given user. */
    public static final String GET_TOTAL_EXPENSE_AMOUNT =
            "SELECT COALESCE(SUM(amount), 0) AS total FROM expense WHERE user_id = ?";
}
