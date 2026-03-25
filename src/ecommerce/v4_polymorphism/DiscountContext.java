package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Kontekst rabatu
 */
public class DiscountContext {
    private final Customer customer;
    private final BigDecimal subtotal;
    private final String discountCode;

    public DiscountContext(Customer customer, BigDecimal subtotal, String discountCode) {
        this.customer = customer;
        this.subtotal = subtotal;
        this.discountCode = discountCode;
    }

    public Customer getCustomer() { return customer; }
    public BigDecimal getSubtotal() { return subtotal; }
    public String getDiscountCode() { return discountCode; }
}

