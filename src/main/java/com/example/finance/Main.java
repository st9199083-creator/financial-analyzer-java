package com.example.finance;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {

    private static final String CSV_URL = "https://informer.com.ua/dut/java/pr2.csv";

    public static void main(String[] args) {
        List<Transaction> transactions = TransactionCSVReader.readTransactions(CSV_URL);

        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        String monthYear = "01-2024";
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        String startDate = "01-12-2023";
        String endDate = "31-12-2023";
        Optional<Transaction> maxExpense = TransactionAnalyzer.findMaxExpenseInPeriod(transactions, startDate, endDate);
        Optional<Transaction> minExpense = TransactionAnalyzer.findMinExpenseInPeriod(transactions, startDate, endDate);
        TransactionReportGenerator.printPeriodMinMaxExpensesReport(startDate, endDate, maxExpense, minExpense);

        Map<String, Double> expensesByCategory = TransactionAnalyzer.calculateExpensesByCategory(transactions);
        TransactionReportGenerator.printExpensesSummaryReport("Сумарні витрати по категоріях", expensesByCategory);

        Map<String, Double> expensesByMonth = TransactionAnalyzer.calculateExpensesByMonth(transactions);
        TransactionReportGenerator.printExpensesSummaryReport("Сумарні витрати по місяцях", expensesByMonth);
    }
}
