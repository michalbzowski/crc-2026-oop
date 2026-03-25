package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Implementacja płatności BLIK (polska metoda płatności)
 *
 * Przykład jak łatwo dodać nową metodę płatności
 * bez modyfikacji istniejącego kodu!
 */
public class BlikPayment implements PaymentMethod {

    private final BlikGateway blikGateway;

    public BlikPayment(BlikGateway blikGateway) {
        this.blikGateway = blikGateway;
    }

    @Override
    public PaymentResult process(PaymentContext context) {
        try {
            // BLIK wymaga kodu 6-cyfrowego od użytkownika
            String transactionId = blikGateway.processPayment(
                context.getCustomer().getPhoneNumber(),
                context.getAmount()
            );
            return PaymentResult.success(transactionId);
        } catch (Exception e) {
            return PaymentResult.failure("BLIK payment failed: " + e.getMessage());
        }
    }

    @Override
    public boolean isAvailableFor(Customer customer) {
        return customer.hasPhoneNumber() && customer.isFromPoland();
    }

    @Override
    public String getDisplayName() {
        return "BLIK";
    }
}

/**
 * Bramka BLIK (zewnętrzny serwis)
 */
interface BlikGateway {
    String processPayment(String phoneNumber, BigDecimal amount);
}

