package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Implementacja płatności kartą kredytową
 */
public class CreditCardPayment implements PaymentMethod {

    private final CreditCardGateway gateway;

    public CreditCardPayment(CreditCardGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public PaymentResult process(PaymentContext context) {
        try {
            String transactionId = gateway.charge(
                context.getCustomer().getCreditCardToken(),
                context.getAmount()
            );
            return PaymentResult.success(transactionId);
        } catch (Exception e) {
            return PaymentResult.failure("Credit card payment failed: " + e.getMessage());
        }
    }

    @Override
    public boolean isAvailableFor(Customer customer) {
        return customer.hasCreditCard();
    }

    @Override
    public String getDisplayName() {
        return "Karta kredytowa";
    }
}

/**
 * Interfejs bramki płatności kartą (zewnętrzny serwis)
 */
interface CreditCardGateway {
    String charge(String cardToken, BigDecimal amount);
}

