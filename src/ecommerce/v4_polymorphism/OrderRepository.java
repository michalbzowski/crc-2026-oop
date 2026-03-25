package ecommerce.v4_polymorphism;

public interface OrderRepository {
    void save(Order order);
    Order findById(String id);
}

