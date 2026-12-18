package com.example.finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

class TransactionAnalyzerTest {

    @Test
    void testCalculateTotalBalance() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2023", 100.0, "Дохід"),
                new Transaction("02-01-2023", -50.0, "Витрата"),
                new Transaction("03-01-2023", 150.0, "Дохід")
        );

        double result = TransactionAnalyzer.calculateTotalBalance(transactions);

        Assertions.assertEquals(200.0, result, 0.001, "Розрахунок загального балансу неправильний");
    }

    @Test
    void testCountTransactionsByMonth() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-02-2023", 50.0, "Дохід"),
                new Transaction("15-02-2023", -20.0, "Витрата"),
                new Transaction("05-03-2023", 100.0, "Дохід")
        );

        int countFeb = TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023");
        int countMar = TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023");

        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("01-01-2024", 10000.0, "Зарплата"));
        for (int i = 1; i <= 12; i++) {
            transactions.add(new Transaction("02-01-2024", -i * 100.0, "Витрата " + i));
        }

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(10, topExpenses.size());
        Assertions.assertEquals(-1200.0, topExpenses.get(0).getAmount());
        Assertions.assertEquals(-300.0, topExpenses.get(9).getAmount());
    }

    @Test
    void testFindMinAndMaxExpenseInPeriod() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("05-12-2023", -7850.0, "Сільпо"),
                new Transaction("10-12-2023", 80000.0, "Зарплата"),
                new Transaction("18-12-2023", -600.0, "Кав'ярня"),
                new Transaction("05-01-2024", -9000.0, "Техніка")
        );

        Optional<Transaction> maxDec = TransactionAnalyzer.findMaxExpenseInPeriod(
                transactions, "01-12-2023", "31-12-2023");
        Optional<Transaction> minDec = TransactionAnalyzer.findMinExpenseInPeriod(
                transactions, "01-12-2023", "31-12-2023");

        Assertions.assertTrue(maxDec.isPresent());
        Assertions.assertTrue(minDec.isPresent());
        Assertions.assertEquals("Сільпо", maxDec.get().getDescription());
        Assertions.assertEquals("Кав'ярня", minDec.get().getDescription());
    }

    @Test
    void testCalculateExpensesByCategoryAndMonth() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("05-12-2023", -1000.0, "Сільпо"),
                new Transaction("15-12-2023", -500.0, "Сільпо"),
                new Transaction("05-01-2024", -2000.0, "Аптека"),
                new Transaction("10-01-2024", 15000.0, "Зарплата")
        );

        Map<String, Double> byCategory = TransactionAnalyzer.calculateExpensesByCategory(transactions);
        Map<String, Double> byMonth = TransactionAnalyzer.calculateExpensesByMonth(transactions);

        Assertions.assertEquals(1500.0, byCategory.get("Сільпо"));
        Assertions.assertEquals(2000.0, byCategory.get("Аптека"));
        Assertions.assertEquals(1500.0, byMonth.get("12-2023"));
        Assertions.assertEquals(2000.0, byMonth.get("01-2024"));
    }
}
