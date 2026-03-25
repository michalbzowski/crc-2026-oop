package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Implementacja płatności PayPal
 */
public class PayPalPayment implements PaymentMethod {

    private final PayPalClient payPalClient;

    public PayPalPayment(PayPalClient payPalClient) {
        this.payPalClient = payPalClient;
    }

    @Override
    public PaymentResult process(PaymentContext context) {
        try {
            String transactionId = payPalClient.createPayment(
                context.getCustomer().getEmail(),
                context.getAmount(),
                context.getOrderId()
            );
            return PaymentResult.success(transactionId);
        } catch (Exception e) {
            return PaymentResult.failure("PayPal payment failed: " + e.getMessage());
        }
    }

    @Override
    public boolean isAvailableFor(Customer customer) {
        return customer.hasEmail(); // PayPal wymaga emaila
    }

    @Override
    public String getDisplayName() {
        return "PayPal";
    }
}

/**
 * Klient PayPal (zewnętrzny serwis)
 */
interface PayPalClient {
    String createPayment(String email, BigDecimal amount, String orderId);
}

