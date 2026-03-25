package ecommerce.v4_polymorphism;

/**
 * Repozytoria i serwisy (interfejsy do wstrzykiwania zależności)
 */
public interface CustomerRepository {
    Customer findById(Long id);
    void save(Customer customer);
}

