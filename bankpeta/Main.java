import java.util.Scanner;

public class Main {

    private static Bank bank = new Bank();
    private static Scanner scanner = new Scanner(System.in);
    private static InputHelper input = new InputHelper(scanner);

    public static void main(String[] args) {
        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║     WELCOME TO JAVA BANKING SYSTEM       ║");
        System.out.println("  ╚══════════════════════════════════════════╝");

        boolean running = true;

        while (running) {
            showMainMenu();
            int choice = input.readInt("  ➤ Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    loginToAccount();
                    break;
                case 3:
                    running = false;
                    System.out.println("\n  ╔══════════════════════════════════════════╗");
                    System.out.println("  ║   Thank you for using our Bank System!   ║");
                    System.out.println("  ║            Goodbye!                      ║");
                    System.out.println("  ╚══════════════════════════════════════════╝\n");
                    break;
                default:
                    System.out.println("\n    Invalid choice. Please select 1, 2, or 3.");
            }
        }
        scanner.close();
    }

    // ==================== MAIN MENU ====================
    private static void showMainMenu() {
        System.out.println("\n  ┌──────────────────────────────────────────┐");
        System.out.println("  │              MAIN MENU                   │");
        System.out.println("  ├──────────────────────────────────────────┤");
        System.out.println("  │  [1] Create New Account                  │");
        System.out.println("  │  [2] Login to Account                    │");
        System.out.println("  │  [3] Exit                                │");
        System.out.println("  └──────────────────────────────────────────┘");
    }

    // ==================== CREATE ACCOUNT ====================
    private static void createAccount() {
        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║          CREATE NEW ACCOUNT              ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.println("  ║  Type 0 at any time to go back.          ║");
        System.out.println("  ╚══════════════════════════════════════════╝");

        String fullName = input.readString("  Enter Full Name: ");
        if (fullName.equals("0")) {
            System.out.println("\n     Returning to Main Menu...");
            return;
        }
        if (fullName.isEmpty()) {
            System.out.println("    Name cannot be empty.");
            return;
        }

        String pin = input.readPin("  Create a 4-digit PIN: ");
        if (pin.equals("0")) {
            System.out.println("\n     Returning to Main Menu...");
            return;
        }

        String confirmPin = input.readPin("  Confirm your 4-digit PIN: ");
        if (confirmPin.equals("0")) {
            System.out.println("\n     Returning to Main Menu...");
            return;
        }
        if (!pin.equals(confirmPin)) {
            System.out.println("    PINs do not match. Account creation cancelled.");
            return;
        }

        BankAccount account = bank.createAccount(fullName, pin);

        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║       ACCOUNT CREATED SUCCESSFULLY!      ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.printf("  ║  Account Name:   %-23s ║%n", account.getFullName());
        System.out.printf("  ║  Balance:        Php %,.2f                ║%n", account.getBalance());
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.println("  ║     Please remember your Full Name       ║");
        System.out.println("  ║     and PIN for future logins.           ║");
        System.out.println("  ╚══════════════════════════════════════════╝");

        System.out.printf("\n   Automatically logged in. Welcome, %s!%n", account.getFullName());
        accountMenuLoop(account);
    }

    // ==================== LOGIN ====================
    private static void loginToAccount() {
        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║            ACCOUNT LOGIN                 ║");
        System.out.println("  ╠══════════════════════════════════════════╣");
        System.out.println("  ║  Type 0 at any time to go back.         ║");
        System.out.println("  ╚══════════════════════════════════════════╝");

        String fullName = input.readString("  Enter Full Name: ");
        if (fullName.equals("0")) {
            System.out.println("\n    Returning to Main Menu...");
            return;
        }

        String pin = input.readPin("  Enter your 4-digit PIN: ");
        if (pin.equals("0")) {
            System.out.println("\n    Returning to Main Menu...");
            return;
        }

        BankAccount account = bank.login(fullName, pin);

        if (account == null) {
            System.out.println("\n   Invalid name or PIN. Please try again.");
            return;
        }

        System.out.printf("\n   Login successful! Welcome, %s!%n", account.getFullName());
        accountMenuLoop(account);
    }

    // ==================== ACCOUNT MENU LOOP ====================
    private static void accountMenuLoop(BankAccount account) {
        boolean loggedIn = true;
        while (loggedIn) {
            showAccountMenu(account);
            int choice = input.readInt("   Enter your choice: ");

            switch (choice) {
                case 1:
                    handleDeposit(account);
                    break;
                case 2:
                    handleWithdrawal(account);
                    break;
                case 3:
                    account.viewBalance();
                    break;
                case 4:
                    account.viewTransactionHistory();
                    break;
                case 5:
                    loggedIn = false;
                    System.out.printf("\n   Goodbye, %s! You have been logged out.%n", account.getFullName());
                    break;
                default:
                    System.out.println("\n   Invalid choice. Please select 1-5.");
            }
        }
    }

    // ==================== ACCOUNT MENU ====================
    private static void showAccountMenu(BankAccount account) {
        System.out.println("\n  ┌──────────────────────────────────────────┐");
        System.out.printf("  │  Welcome, %-30s │%n", account.getFullName());
        System.out.println("  ├──────────────────────────────────────────┤");
        System.out.println("  │            ACCOUNT MENU                  │");
        System.out.println("  ├──────────────────────────────────────────┤");
        System.out.println("  │  [1] Deposit                             │");
        System.out.println("  │  [2] Withdraw                            │");
        System.out.println("  │  [3] View Balance                        │");
        System.out.println("  │  [4] Transaction History                 │");
        System.out.println("  │  [5] Logout                              │");
        System.out.println("  └──────────────────────────────────────────┘");
    }

    // ==================== DEPOSIT ====================
    private static void handleDeposit(BankAccount account) {
        System.out.println("\n  ── DEPOSIT ──────────────────────────────");
        double amount = input.readDouble("  Enter deposit amount: Php ");
        account.deposit(amount);
    }

    // ==================== WITHDRAWAL ====================
    private static void handleWithdrawal(BankAccount account) {
        System.out.println("\n  ── WITHDRAWAL ───────────────────────────");
        System.out.printf("  Available Balance: Php %,.2f%n", account.getBalance());
        double amount = input.readDouble("  Enter withdrawal amount: Php ");
        account.withdraw(amount);
    }
}