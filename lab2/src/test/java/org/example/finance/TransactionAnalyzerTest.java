
package org.example.finance;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionAnalyzerTest {

    @Test
    public void testCalculateTotalBalance() {
        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction("01-01-2024", 1000, "Зарплата"));
        transactions.add(new Transaction("02-01-2024", -300, "Магазин"));
        transactions.add(new Transaction("03-01-2024", 500, "Премія"));

        double result =
                TransactionAnalyzer.calculateTotalBalance(transactions);

        assertEquals(1200.0, result, 0.001);
    }

    @Test
    public void testCountTransactionsByMonth() {
        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction("01-01-2024", 1000, "Зарплата"));
        transactions.add(new Transaction("15-01-2024", -300, "Магазин"));
        transactions.add(new Transaction("01-02-2024", -200, "Аптека"));

        int result = TransactionAnalyzer.countTransactionsByMonth(
                transactions, "01-2024");

        assertEquals(2, result);
    }

    @Test
    public void testFindTopExpenses() {
        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction("01-01-2024", -500, "Магазин"));
        transactions.add(new Transaction("02-01-2024", -2000, "Оренда"));
        transactions.add(new Transaction("03-01-2024", -1000, "Аптека"));
        transactions.add(new Transaction("04-01-2024", 5000, "Зарплата"));

        List<Transaction> result =
                TransactionAnalyzer.findTopExpenses(transactions);

        assertEquals(3, result.size());
        assertEquals(-2000.0, result.get(0).getAmount(), 0.001);
    }

    @Test
    public void testFindLargestAndSmallestExpense() {
        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction("05-01-2024", -500, "Кав'ярня"));
        transactions.add(new Transaction("10-01-2024", -3000, "Оренда"));
        transactions.add(new Transaction("15-01-2024", -1000, "Магазин"));

        Transaction largest = TransactionAnalyzer.findLargestExpense(
                transactions, "01-01-2024", "31-01-2024");

        Transaction smallest = TransactionAnalyzer.findSmallestExpense(
                transactions, "01-01-2024", "31-01-2024");

        assertEquals(-3000.0, largest.getAmount(), 0.001);
        assertEquals(-500.0, smallest.getAmount(), 0.001);
    }
}
