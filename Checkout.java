class InsufficientFundsException extends Exception  {
    public InsufficientFundsException(String msg) { 
super(msg);
}
}

public class Checkout {
    public void processPayment(double balance, double total) throws InsufficientFundsException {
        try {
            if (total < 0) {throw new IllegalArgumentException("Negative Price Detected!");
            if (total > balance) {throw new InsufficientFundsException("Balance too low!");
            System.out.println("Payment Successful!");
        } 
catch (InsufficientFundsException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } 
finally {
            System.out.println("Closing Database Connection...");
        }
    }
}