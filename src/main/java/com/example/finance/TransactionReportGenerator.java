package com.example.finance;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {

    private static final double AMOUNT_PER_STAR = 1000.0;

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("Загальний баланс: %.2f%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.printf("  %s (%s): %.2f%n",
                    expense.getDescription(), expense.getDate(), expense.getAmount());
        }
    }

    public static void printPeriodMinMaxExpensesReport(
            String startDate, String endDate,
            Optional<Transaction> maxExpense, Optional<Transaction> minExpense) {
        System.out.println("\nВитрати за період з " + startDate + " по " + endDate + ":");
        if (maxExpense.isEmpty() || minExpense.isEmpty()) {
            System.out.println("  За вказаний період витрат не знайдено.");
            return;
        }
        Transaction max = maxExpense.get();
        Transaction min = minExpense.get();
        System.out.printf("  Найбільша витрата: %s (%s) -> %.2f%n",
                max.getDescription(), max.getDate(), max.getAmount());
        System.out.printf("  Найменша витрата:  %s (%s) -> %.2f%n",
                min.getDescription(), min.getDate(), min.getAmount());
    }

    public static void printExpensesSummaryReport(String title, Map<String, Double> expensesByGroup) {
        System.out.println("\n" + title + " (1 * = " + (int) AMOUNT_PER_STAR + " грн):");
        for (Map.Entry<String, Double> entry : expensesByGroup.entrySet()) {
            double amount = entry.getValue();
            int starsCount = Math.max(1, (int) Math.round(amount / AMOUNT_PER_STAR));
            String stars = "*".repeat(starsCount);
            System.out.printf("  %-25s | %9.2f грн | %s%n", entry.getKey(), amount, stars);
        }
    }
}
