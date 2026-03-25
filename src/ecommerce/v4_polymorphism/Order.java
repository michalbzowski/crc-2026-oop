package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Zamówienie
 */
public class Order {
    private final String id;
    private final Customer customer;
    private final Cart cart;
    private final BigDecimal totalAmount;
    private final BigDecimal discount;
    private final BigDecimal deliveryCost;
    private final String transactionId;
    private final String deliveryMethod;
    private final int estimatedDays;

    public Order(String id, Customer customer, Cart cart, BigDecimal totalAmount,
                 BigDecimal discount, BigDecimal deliveryCost, String transactionId,
                 String deliveryMethod, int estimatedDays) {
        this.id = id;
        this.customer = customer;
        this.cart = cart;
        this.totalAmount = totalAmount;
        this.discount = discount;
        this.deliveryCost = deliveryCost;
        this.transactionId = transactionId;
        this.deliveryMethod = deliveryMethod;
        this.estimatedDays = estimatedDays;
    }

    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Cart getCart() { return cart; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public BigDecimal getDiscount() { return discount; }
    public BigDecimal getDeliveryCost() { return deliveryCost; }
    public String getTransactionId() { return transactionId; }
    public String getDeliveryMethod() { return deliveryMethod; }
    public int getEstimatedDays() { return estimatedDays; }
}

