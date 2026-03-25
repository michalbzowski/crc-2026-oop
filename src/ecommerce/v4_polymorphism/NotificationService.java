package ecommerce.v4_polymorphism;

public interface NotificationService {
    void sendOrderConfirmation(Customer customer, Order order);
    void scheduleDelivery(Order order);
}

