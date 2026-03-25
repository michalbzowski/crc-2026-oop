package ecommerce.v4_polymorphism;

/**
 * Wynik przetwarzania płatności
 */
public class PaymentResult {
    private final boolean success;
    private final String transactionId;
    private final String errorMessage;

    private PaymentResult(boolean success, String transactionId, String errorMessage) {
        this.success = success;
        this.transactionId = transactionId;
        this.errorMessage = errorMessage;
    }

    public static PaymentResult success(String transactionId) {
        return new PaymentResult(true, transactionId, null);
    }

    public static PaymentResult failure(String errorMessage) {
        return new PaymentResult(false, null, errorMessage);
    }

    public void validate() {
        if (!success) {
            throw new PaymentFailedException(errorMessage);
        }
    }

    public boolean isSuccess() { return success; }
    public String getTransactionId() { return transactionId; }
    public String getErrorMessage() { return errorMessage; }
}

class PaymentFailedException extends RuntimeException {
    public PaymentFailedException(String message) {
        super(message);
    }
}

