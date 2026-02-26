package com.deloitte.ems.util;

import com.deloitte.ems.model.Expense;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class providing static sorting methods for lists of {@link Expense} objects.
 * All sorting is performed via Java Streams and Comparators – original list is untouched.
 */
public final class ExpenseSorter {

    private ExpenseSorter() {}

    /**
     * Sorts expenses alphabetically by their {@code type} name.
     *
     * @param expenses source list (not mutated)
     * @return new sorted list
     */
    public static List<Expense> sortByType(List<Expense> expenses) {
        return expenses.stream()
                .sorted(Comparator.comparing(e -> e.getType().name()))
                .collect(Collectors.toList());
    }

    /**
     * Sorts expenses in ascending order of {@code amount}.
     *
     * @param expenses source list (not mutated)
     * @return new sorted list
     */
    public static List<Expense> sortByAmount(List<Expense> expenses) {
        return expenses.stream()
                .sorted(Comparator.comparingDouble(Expense::getAmount))
                .collect(Collectors.toList());
    }

    /**
     * Sorts expenses in ascending order of {@code date} (oldest first).
     *
     * @param expenses source list (not mutated)
     * @return new sorted list
     */
    public static List<Expense> sortByDate(List<Expense> expenses) {
        return expenses.stream()
                .sorted(Comparator.comparing(Expense::getDate))
                .collect(Collectors.toList());
    }
}
