import java.util.NoSuchElementException;
import java.util.Scanner;

/** Entry point of the Banking Application. */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new BankingApp(scanner).start();
        } catch (NoSuchElementException e) {
            // Input ended unexpectedly (for example Ctrl+D), so exit cleanly
            System.out.println("\nInput closed. Exiting application.");
        }
    }
}
