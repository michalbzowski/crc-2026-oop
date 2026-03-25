package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Implementacja płatności z kredytu klienta (saldo w sklepie)
 */
public class CustomerCreditPayment implements PaymentMethod {

    @Override
    public PaymentResult process(PaymentContext context) {
        Customer customer = context.getCustomer();
        BigDecimal amount = context.getAmount();

        if (customer.getCredit().compareTo(amount) < 0) {
            return PaymentResult.failure("Insufficient customer credit");
        }

        customer.deductCredit(amount);
        String transactionId = "CREDIT_" + System.currentTimeMillis();
        return PaymentResult.success(transactionId);
    }

    @Override
    public boolean isAvailableFor(Customer customer) {
        return customer.getCredit().compareTo(BigDecimal.ZERO) > 0;
    }

    @Override
    public String getDisplayName() {
        return "Saldo klienta";
    }
}

