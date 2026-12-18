package com.example.finance;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter MONTH_YEAR_FORMATTER = DateTimeFormatter.ofPattern("MM-yyyy");

    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            LocalDate date = parseDate(transaction.getDate());
            if (date.format(MONTH_YEAR_FORMATTER).equals(monthYear)) {
                count++;
            }
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparingDouble(Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    public static Optional<Transaction> findMaxExpenseInPeriod(
            List<Transaction> transactions, String startDateStr, String endDateStr) {
        LocalDate start = parseDate(startDateStr);
        LocalDate end = parseDate(endDateStr);
        return transactions.stream()
                .filter(t -> t.getAmount() < 0 && isWithinPeriod(parseDate(t.getDate()), start, end))
                .min(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Optional<Transaction> findMinExpenseInPeriod(
            List<Transaction> transactions, String startDateStr, String endDateStr) {
        LocalDate start = parseDate(startDateStr);
        LocalDate end = parseDate(endDateStr);
        return transactions.stream()
                .filter(t -> t.getAmount() < 0 && isWithinPeriod(parseDate(t.getDate()), start, end))
                .max(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Map<String, Double> calculateExpensesByCategory(List<Transaction> transactions) {
        Map<String, Double> result = new LinkedHashMap<>();
        for (Transaction transaction : transactions) {
            if (transaction.getAmount() < 0) {
                String category = transaction.getDescription();
                result.merge(category, Math.abs(transaction.getAmount()), Double::sum);
            }
        }
        return result;
    }

    public static Map<String, Double> calculateExpensesByMonth(List<Transaction> transactions) {
        Map<String, Double> result = new LinkedHashMap<>();
        for (Transaction transaction : transactions) {
            if (transaction.getAmount() < 0) {
                String monthYear = parseDate(transaction.getDate()).format(MONTH_YEAR_FORMATTER);
                result.merge(monthYear, Math.abs(transaction.getAmount()), Double::sum);
            }
        }
        return result;
    }

    private static LocalDate parseDate(String date) {
        return LocalDate.parse(date, DATE_FORMATTER);
    }

    private static boolean isWithinPeriod(LocalDate date, LocalDate start, LocalDate end) {
        return !date.isBefore(start) && !date.isAfter(end);
    }
}
