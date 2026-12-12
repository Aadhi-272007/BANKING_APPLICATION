import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Stores the balance and performs the account operations (deposit, withdraw, balance inquiry). */
public class BankAccount {
    private final String holderName;
    private double balance;
    private final List<String> transactions = new ArrayList<>();

    public BankAccount(String holderName, double openingBalance) {
        validateHolderName(holderName);
        validateOpeningBalance(openingBalance);
        this.holderName = holderName.trim();
        this.balance = openingBalance;
        if (openingBalance > 0) {
            recordTransaction("Opening balance", openingBalance);
        }
    }

    public static void validateHolderName(String holderName) {
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (!holderName.trim().matches("[A-Za-z][A-Za-z .'-]*")) {
            throw new IllegalArgumentException("Name may contain only letters, spaces, '.', ''' and '-'.");
        }
    }

    public static void validateOpeningBalance(double openingBalance) {
        if (!Double.isFinite(openingBalance) || openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance must be a valid number and cannot be negative.");
        }
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    /** Read-only view so callers cannot modify the history directly. */
    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactions);
    }

    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        recordTransaction("Deposit", amount);
    }

    /** Rejects invalid amounts and overdrafts; the balance is only changed when the withdrawal is allowed. */
    public void withdraw(double amount) throws InsufficientFundsException {
        validateAmount(amount);
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        balance -= amount;
        recordTransaction("Withdrawal", amount);
    }

    // NaN and Infinity parse successfully as doubles, so they are rejected explicitly
    private void validateAmount(double amount) {
        if (!Double.isFinite(amount)) {
            throw new IllegalArgumentException("Amount must be a valid number.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    private void recordTransaction(String type, double amount) {
        transactions.add(String.format("%-16s %10.2f | Balance: %.2f", type, amount, balance));
    }
}
