package com.deloitte.ems.model;

import java.time.LocalDate;

/**
 * Model class representing an expense record in the EMS system.
 */
public class Expense {

    private int         expenseId;
    private ExpenseType type;
    private String      title;
    private String      description;
    private double      amount;
    private LocalDate   date;
    private int         userId;

    // -------------------------------------------------------
    // Constructors
    // -------------------------------------------------------

    public Expense() {}

    public Expense(int expenseId, ExpenseType type, String title,
                   String description, double amount, LocalDate date, int userId) {
        this.expenseId   = expenseId;
        this.type        = type;
        this.title       = title;
        this.description = description;
        this.amount      = amount;
        this.date        = date;
        this.userId      = userId;
    }

    /** Constructor used when creating a new expense (no id yet). */
    public Expense(ExpenseType type, String title, String description,
                   double amount, LocalDate date, int userId) {
        this.type        = type;
        this.title       = title;
        this.description = description;
        this.amount      = amount;
        this.date        = date;
        this.userId      = userId;
    }

    // -------------------------------------------------------
    // Getters & Setters
    // -------------------------------------------------------

    public int getExpenseId() { return expenseId; }
    public void setExpenseId(int expenseId) { this.expenseId = expenseId; }

    public ExpenseType getType() { return type; }
    public void setType(ExpenseType type) { this.type = type; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    // -------------------------------------------------------
    // toString
    // -------------------------------------------------------

    @Override
    public String toString() {
        return "Expense{" +
               "expenseId="   + expenseId   +
               ", type="      + type        +
               ", title='"    + title       + '\'' +
               ", amount="    + amount      +
               ", date="      + date        +
               ", userId="    + userId      +
               '}';
    }
}
