
package org.example.finance;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        List<Transaction> transactions =
                TransactionCSVReader.readTransactions(filePath);

        System.out.println("Усі транзакції:");

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }

        double balance =
                TransactionAnalyzer.calculateTotalBalance(transactions);

        TransactionReportGenerator.printBalanceReport(balance);

        String monthYear = "01-2024";

        int count = TransactionAnalyzer.countTransactionsByMonth(
                transactions, monthYear);

        TransactionReportGenerator.printTransactionsCountByMonth(
                monthYear, count);

        List<Transaction> topExpenses =
                TransactionAnalyzer.findTopExpenses(transactions);

        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        String startDate = "01-01-2024";
        String endDate = "31-12-2024";

        Transaction largest = TransactionAnalyzer.findLargestExpense(
                transactions, startDate, endDate);

        Transaction smallest = TransactionAnalyzer.findSmallestExpense(
                transactions, startDate, endDate);

        TransactionReportGenerator.printExpenseReport(largest, smallest);

        // Звіт про витрати за місяцями
        System.out.println("\nЗвіт про витрати за місяцями:");

        TransactionAnalyzer.printMonthlyExpenseReport(transactions);
    }
}
