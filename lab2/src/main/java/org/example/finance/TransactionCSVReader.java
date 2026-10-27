
package org.example.finance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    private TransactionCSVReader() {
    }

    public static List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();

        try {
            URL url = new URL(filePath);

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream()))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");

                    Transaction transaction = new Transaction(
                            values[0],
                            Double.parseDouble(values[1]),
                            values[2]
                    );

                    transactions.add(transaction);
                }
            }

        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }

        return transactions;
    }
}
