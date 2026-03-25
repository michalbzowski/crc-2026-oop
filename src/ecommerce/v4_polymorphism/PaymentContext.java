package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Kontekst płatności - zawiera wszystkie dane potrzebne do przetworzenia płatności
 */
public class PaymentContext {
    private final Customer customer;
    private final BigDecimal amount;
    private final String orderId;

    public PaymentContext(Customer customer, BigDecimal amount, String orderId) {
        this.customer = customer;
        this.amount = amount;
        this.orderId = orderId;
    }

    public Customer getCustomer() { return customer; }
    public BigDecimal getAmount() { return amount; }
    public String getOrderId() { return orderId; }
}

