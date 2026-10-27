
package org.example.finance;

import java.util.List;

public abstract class TransactionReportGenerator {

    private TransactionReportGenerator() {
    }

    // Виведення загального балансу
    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    // Виведення кількості транзакцій за місяць
    public static void printTransactionsCountByMonth(
            String monthYear, int count) {

        System.out.println(
                "Кількість транзакцій за " + monthYear + ": " + count);
    }

    // Виведення 10 найбільших витрат
    public static void printTopExpensesReport(
            List<Transaction> topExpenses) {

        System.out.println("\n10 найбільших витрат:");

        for (Transaction expense : topExpenses) {
            System.out.println(
                    expense.getDescription() + ": " + expense.getAmount());
        }
    }

    // Виведення найбільшої та найменшої витрати
    public static void printExpenseReport(
            Transaction largest, Transaction smallest) {

        System.out.println("\nНайбільша витрата:");

        if (largest != null) {
            System.out.println(
                    largest.getDescription() + ": " + largest.getAmount());
        } else {
            System.out.println("Витрат не знайдено.");
        }

        System.out.println("\nНайменша витрата:");

        if (smallest != null) {
            System.out.println(
                    smallest.getDescription() + ": " + smallest.getAmount());
        } else {
            System.out.println("Витрат не знайдено.");
        }
    }
}
