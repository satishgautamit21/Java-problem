package BankTransactionAnalyzer;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class Transaction {
        String transactionId;
        String account;
        String type;
        double amount;
        String category;
        String date;

        Transaction(String transactionId, String account, String type, double amount, String category, String date) {
            this.transactionId = transactionId;
            this.account = account;
            this.type = type;
            this.amount = amount;
            this.category = category;
            this.date = date;
        }

        @Override
        public String toString() {
            return String.format("Transaction{id='%s', account='%s', type='%s', amount=%.2f, category='%s', date='%s'}", transactionId, account, type, amount, category, date);
        }
    }

    static class TransactionAnalyzer {
        private final List<Transaction> transactions;

        TransactionAnalyzer(List<Transaction> transactions) {
            this.transactions = transactions;
        }

        double netBalanceChange() {
            return transactions.stream().mapToDouble(t -> t.type.equals("Deposit") ? t.amount : -t.amount).sum();
        }

        Map<String, Double> netByAccount() {
            return transactions.stream()
                    .collect(Collectors.groupingBy(t -> t.account, LinkedHashMap::new,
                            Collectors.summingDouble(t -> t.type.equals("Deposit") ? t.amount : -t.amount)));
        }

        Map<String, Double> totalByCategory() {
            return transactions.stream()
                    .collect(Collectors.groupingBy(t -> t.category, LinkedHashMap::new,
                            Collectors.summingDouble(t -> t.amount)));
        }

        List<Transaction> highValueTransactions(double threshold) {
            return transactions.stream()
                    .filter((Transaction t) -> Math.abs(t.amount) >= threshold)
                    .sorted(Comparator.comparingDouble((Transaction t) -> Math.abs(t.amount)).reversed())
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("T1001", "A100", "Deposit", 5000, "Salary", "2026-07-01"),
                new Transaction("T1002", "A100", "Withdrawal", 2000, "Bill", "2026-07-02"),
                new Transaction("T1003", "A200", "Deposit", 8000, "Refund", "2026-07-03"),
                new Transaction("T1004", "A200", "Withdrawal", 1500, "Shopping", "2026-07-04"),
                new Transaction("T1005", "A100", "Withdrawal", 3500, "Rent", "2026-07-05")
        );

        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);

        System.out.println("Transactions:");
        transactions.forEach(System.out::println);
        System.out.println("\nNet balance change: " + analyzer.netBalanceChange());
        System.out.println("\nNet by account: " + analyzer.netByAccount());
        System.out.println("\nTotal by category: " + analyzer.totalByCategory());
        System.out.println("\nHigh value transactions (>=3000):");
        analyzer.highValueTransactions(3000).forEach(System.out::println);
    }
}
