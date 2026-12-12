import java.util.List;
import java.util.Scanner;

/** Handles the menu and all user interaction; the account logic stays in BankAccount. */
public class BankingApp {
    private static final int EXIT_OPTION = 5;

    private final Scanner scanner;
    private BankAccount account;

    public BankingApp(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("===== Banking Application =====");
        account = createAccount();
        System.out.println("Account created for " + account.getHolderName() + ".");

        int choice;
        do {
            displayMenu();
            choice = readMenuChoice();
            switch (choice) {
                case 1 -> deposit();
                case 2 -> withdraw();
                case 3 -> displayBalance();
                case 4 -> displayTransactionHistory();
                case EXIT_OPTION -> System.out.println("Thank you for banking with us. Goodbye!");
                default -> System.out.println("Invalid choice. Please enter a number from 1 to " + EXIT_OPTION + ".");
            }
        } while (choice != EXIT_OPTION);
    }

    private void displayMenu() {
        System.out.println("\n===== Main Menu =====");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Balance Inquiry");
        System.out.println("4. Transaction History");
        System.out.println("5. Exit");
    }

    /** Asks for each detail separately and repeats a question until its answer is valid. */
    private BankAccount createAccount() {
        String name = readValidHolderName();
        double openingBalance = readValidOpeningBalance();
        return new BankAccount(name, openingBalance);
    }

    private String readValidHolderName() {
        while (true) {
            String name = readLine("Enter account holder name: ");
            try {
                BankAccount.validateHolderName(name);
                return name;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private double readValidOpeningBalance() {
        while (true) {
            try {
                double openingBalance = Double.parseDouble(readLine("Enter opening balance: "));
                BankAccount.validateOpeningBalance(openingBalance);
                return openingBalance;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void deposit() {
        try {
            double amount = Double.parseDouble(readLine("Enter deposit amount: "));
            account.deposit(amount);
            System.out.println("Deposit successful.");
            displayBalance();
        } catch (NumberFormatException e) {
            // must come before IllegalArgumentException, which is its parent class
            System.out.println("Invalid input. Please enter a numeric value.");
        } catch (IllegalArgumentException e) {
            System.out.println("Deposit failed. " + e.getMessage());
        }
    }

    private void withdraw() {
        try {
            double amount = Double.parseDouble(readLine("Enter withdrawal amount: "));
            account.withdraw(amount);
            System.out.println("Withdrawal successful.");
            displayBalance();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a numeric value.");
        } catch (InsufficientFundsException | IllegalArgumentException e) {
            System.out.println("Withdrawal failed. " + e.getMessage());
        }
    }

    private void displayBalance() {
        System.out.printf("Current Balance: %.2f%n", account.getBalance());
    }

    private void displayTransactionHistory() {
        List<String> history = account.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("===== Transaction History =====");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    /** Returns -1 for non-numeric input so the menu reports it as an invalid choice. */
    private int readMenuChoice() {
        try {
            return Integer.parseInt(readLine("Enter your choice: "));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
