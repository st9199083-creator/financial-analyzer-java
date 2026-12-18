package com.example.finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class TransactionCSVReaderTest {

    @Test
    void testParseTransactionsFromReader() throws IOException {
        String csv = """
                05-12-2023,-7850,Сільпо
                10-12-2023,80000,Зарплата
                
                18-12-2023,-600,Кав'ярня
                """;
        BufferedReader reader = new BufferedReader(new StringReader(csv));

        List<Transaction> transactions = TransactionCSVReader.parseTransactions(reader);

        Assertions.assertEquals(3, transactions.size());
        Assertions.assertEquals(new Transaction("05-12-2023", -7850.0, "Сільпо"), transactions.get(0));
        Assertions.assertEquals(new Transaction("10-12-2023", 80000.0, "Зарплата"), transactions.get(1));
        Assertions.assertEquals(new Transaction("18-12-2023", -600.0, "Кав'ярня"), transactions.get(2));
    }

    @Test
    void testReadTransactionsFromLocalFile(@TempDir Path tempDir) throws IOException {
        Path csvFile = tempDir.resolve("test-transactions.csv");
        Files.writeString(csvFile, "01-01-2024,-1500,Аптека\n02-01-2024,5000,Премія\n", StandardCharsets.UTF_8);

        List<Transaction> transactions = TransactionCSVReader.readTransactions(csvFile.toString());

        Assertions.assertEquals(2, transactions.size());
        Assertions.assertEquals("Аптека", transactions.get(0).getDescription());
        Assertions.assertEquals(5000.0, transactions.get(1).getAmount());
    }
}
