import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private final String fullName;
    private final String pin;
    private double balance;
    private final List<String> transactionHistory;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public BankAccount(String fullName, String pin) {
        this.fullName = fullName;
        this.pin = pin;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
        addTransaction("Account created");
    }

    // Geters
    public String getFullName() {
        return fullName;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    // DEPOSIT
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("  [X] Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
        addTransaction(String.format("Deposited Php %,.2f", amount));

        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║           DEPOSIT SUCCESSFUL             ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf("  ║  Amount:     Php %,.2f%n", amount);
        System.out.printf("  ║  Balance:    Php %,.2f%n", balance);
        System.out.println("  ╚══════════════════════════════════════════╝");
    }

    // WITHDRAW
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("  [X] Withdrawal amount must be greater than zero.");
            return;
        }
        if (amount > balance) {
            System.out.println("  [X] Insufficient balance.");
            System.out.printf("  Available: Php %,.2f | Requested: Php %,.2f%n", balance, amount);
            return;
        }
        balance -= amount;
        addTransaction(String.format("Withdrew Php %,.2f", amount));

        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║       [OK] WITHDRAWAL SUCCESSFUL         ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf("  ║  Amount:     Php %,.2f%n", amount);
        System.out.printf("  ║  Balance:    Php %,.2f%n", balance);
        System.out.println("  ╚══════════════════════════════════════════╝");
    }

    // VIEW BALANCE
    public void viewBalance() {
        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║            ACCOUNT BALANCE               ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf("  ║  Name:       %-27s ║%n", fullName);
        System.out.printf("  ║  Balance:    Php %,.2f%n", balance);
        System.out.println("  ╚══════════════════════════════════════════╝");
    }

    // TRANSACTION HISTORY
    public void viewTransactionHistory() {
        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║         TRANSACTION HISTORY              ║");
        System.out.println("  ╠══════════════════════════════════════════╣");

        if (transactionHistory.isEmpty()) {
            System.out.println("  ║  No transactions yet.                   ║");
        } else {
            for (int i = 0; i < transactionHistory.size(); i++) {
                System.out.printf("  ║  %d. %s%n", i + 1, transactionHistory.get(i));
            }
        }

        System.out.println("  ╚══════════════════════════════════════════╝");
    }

    // HELPERS
    private void addTransaction(String description) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        transactionHistory.add(String.format("[%s] %s", timestamp, description));
    }
}