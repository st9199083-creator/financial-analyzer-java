package com.example.finance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(String source) {
        try (BufferedReader reader = openReader(source)) {
            return parseTransactions(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Не вдалося прочитати транзакції з джерела: " + source, e);
        }
    }

    public static List<Transaction> parseTransactions(BufferedReader reader) throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            Transaction transaction = parseLine(trimmed);
            if (transaction != null) {
                transactions.add(transaction);
            }
        }
        return transactions;
    }

    private static BufferedReader openReader(String source) throws IOException {
        if (source.startsWith("http://") || source.startsWith("https://")) {
            return new BufferedReader(
                    new InputStreamReader(URI.create(source).toURL().openStream(), StandardCharsets.UTF_8)
            );
        }
        return Files.newBufferedReader(Path.of(source), StandardCharsets.UTF_8);
    }

    private static Transaction parseLine(String line) {
        String[] values = line.split(",", 3);
        if (values.length < 3) {
            return null;
        }
        String date = values[0].trim();
        double amount = Double.parseDouble(values[1].trim());
        String description = values[2].trim();
        return new Transaction(date, amount, description);
    }
}
