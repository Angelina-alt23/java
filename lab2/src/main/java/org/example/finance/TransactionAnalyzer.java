
package org.example.finance;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {

    private TransactionAnalyzer() {
    }

    // Розрахунок загального балансу
    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;

        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }

        return balance;
    }

    // Підрахунок транзакцій за місяць
    public static int countTransactionsByMonth(
            List<Transaction> transactions, String monthYear) {

        int count = 0;
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        for (Transaction transaction : transactions) {
            LocalDate date = LocalDate.parse(
                    transaction.getDate(), formatter);

            String transactionMonthYear =
                    date.format(DateTimeFormatter.ofPattern("MM-yyyy"));

            if (transactionMonthYear.equals(monthYear)) {
                count++;
            }
        }

        return count;
    }

    // Пошук 10 найбільших витрат
    public static List<Transaction> findTopExpenses(
            List<Transaction> transactions) {

        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparing(Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    // Пошук найбільшої витрати за період
    public static Transaction findLargestExpense(
            List<Transaction> transactions, String startDate, String endDate) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);

        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate date = LocalDate.parse(
                            t.getDate(), formatter);
                    return !date.isBefore(start) && !date.isAfter(end);
                })
                .min(Comparator.comparingDouble(Transaction::getAmount))
                .orElse(null);
    }

    // Пошук найменшої витрати за період
    public static Transaction findSmallestExpense(
            List<Transaction> transactions, String startDate, String endDate) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);

        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate date = LocalDate.parse(
                            t.getDate(), formatter);
                    return !date.isBefore(start) && !date.isAfter(end);
                })
                .max(Comparator.comparingDouble(Transaction::getAmount))
                .orElse(null);
    }
    // Звіт про витрати за місяцями
    public static void printMonthlyExpenseReport(
            List<Transaction> transactions) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        for (Transaction transaction : transactions) {
            if (transaction.getAmount() < 0) {
                LocalDate date = LocalDate.parse(
                        transaction.getDate(), formatter);

                String month = date.format(
                        DateTimeFormatter.ofPattern("MM-yyyy"));

                int stars = (int) (Math.abs(transaction.getAmount()) / 1000);

                System.out.println(
                        month + " | " + transaction.getDescription()
                                + " | " + "*".repeat(stars));
            }
        }
    }
}
