package com.deloitte.ems.dao;

import com.deloitte.ems.model.Expense;
import com.deloitte.ems.model.ExpenseType;
import com.deloitte.ems.util.DBConnection;
import com.deloitte.ems.util.ExpenseQueryMapper;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC implementation of {@link ExpenseDao}.
 * All statements use {@link PreparedStatement} and try-with-resources for safety.
 */
public class ExpenseDaoImpl implements ExpenseDao {

    // -------------------------------------------------------
    // addExpense
    // -------------------------------------------------------

    @Override
    public boolean addExpense(Expense expense) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(ExpenseQueryMapper.ADD_NEW_EXPENSE_QUERY)) {

            ps.setString(1, expense.getType().name());
            ps.setString(2, expense.getTitle());
            ps.setString(3, expense.getDescription());
            ps.setDouble(4, expense.getAmount());
            ps.setDate(5, Date.valueOf(expense.getDate()));
            ps.setInt(6, expense.getUserId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error adding expense: " + e.getMessage(), e);
        }
    }

    // -------------------------------------------------------
    // updateExpense
    // -------------------------------------------------------

    @Override
    public boolean updateExpense(Expense expense) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(ExpenseQueryMapper.UPDATE_EXPENSE_QUERY)) {

            ps.setString(1, expense.getType().name());
            ps.setString(2, expense.getTitle());
            ps.setString(3, expense.getDescription());
            ps.setDouble(4, expense.getAmount());
            ps.setDate(5, Date.valueOf(expense.getDate()));
            ps.setInt(6, expense.getExpenseId());
            ps.setInt(7, expense.getUserId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error updating expense: " + e.getMessage(), e);
        }
    }

    // -------------------------------------------------------
    // deleteExpense
    // -------------------------------------------------------

    @Override
    public boolean deleteExpense(int expenseId, int userId) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(ExpenseQueryMapper.DELETE_EXPENSE_QUERY)) {

            ps.setInt(1, expenseId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting expense: " + e.getMessage(), e);
        }
    }

    // -------------------------------------------------------
    // getAllExpensesByUser
    // -------------------------------------------------------

    @Override
    public List<Expense> getAllExpensesByUser(int userId) {
        Connection conn = DBConnection.getInstance().getConnection();
        List<Expense> expenses = new ArrayList<>();

        try (PreparedStatement ps = conn.prepareStatement(ExpenseQueryMapper.GET_ALL_EXPENSES_BY_USER)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    expenses.add(mapResultSetToExpense(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching expenses: " + e.getMessage(), e);
        }
        return expenses;
    }

    // -------------------------------------------------------
    // getExpenseById
    // -------------------------------------------------------

    @Override
    public Expense getExpenseById(int expenseId) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(ExpenseQueryMapper.GET_EXPENSE_BY_ID)) {

            ps.setInt(1, expenseId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToExpense(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching expense by id: " + e.getMessage(), e);
        }
        return null;
    }

    // -------------------------------------------------------
    // calculateTotalExpenses
    // -------------------------------------------------------

    @Override
    public double calculateTotalExpenses(int userId) {
        Connection conn = DBConnection.getInstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(ExpenseQueryMapper.GET_TOTAL_EXPENSE_AMOUNT)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("total");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error calculating total expenses: " + e.getMessage(), e);
        }
        return 0.0;
    }

    // -------------------------------------------------------
    // Helper
    // -------------------------------------------------------

    /** Maps a single ResultSet row to an {@link Expense} instance. */
    private Expense mapResultSetToExpense(ResultSet rs) throws SQLException {
        Expense expense = new Expense();
        expense.setExpenseId(rs.getInt("expense_id"));
        expense.setType(ExpenseType.valueOf(rs.getString("type")));
        expense.setTitle(rs.getString("title"));
        expense.setDescription(rs.getString("description"));
        expense.setAmount(rs.getDouble("amount"));

        // Convert java.sql.Date to java.time.LocalDate
        Date sqlDate = rs.getDate("date");
        if (sqlDate != null) {
            expense.setDate(sqlDate.toLocalDate());
        }

        expense.setUserId(rs.getInt("user_id"));
        return expense;
    }
}
