/** Thrown when a withdrawal is larger than the available balance. */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(double requested, double available) {
        super(String.format("Insufficient funds. Requested: %.2f, available: %.2f.", requested, available));
    }
}
