import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<BankAccount> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    // CREATE ACCOUNT
    public BankAccount createAccount(String fullName, String pin) {
        BankAccount account = new BankAccount(fullName, pin);
        accounts.add(account);
        return account;
    }

    // LOGIN
    public BankAccount login(String fullName, String pin) {
        for (BankAccount account : accounts) {
            if (account.getFullName().equalsIgnoreCase(fullName)
                    && account.getPin().equals(pin)) {
                return account;
            }
        }
        return null; // no match found
    }
}