package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Kontekst dostawy - zawiera wszystkie dane potrzebne do obliczenia kosztów dostawy
 */
public class DeliveryContext {
    private final Customer customer;
    private final BigDecimal orderValue;
    private final BigDecimal totalWeight;
    private final Address shippingAddress;

    public DeliveryContext(Customer customer, BigDecimal orderValue,
                           BigDecimal totalWeight, Address shippingAddress) {
        this.customer = customer;
        this.orderValue = orderValue;
        this.totalWeight = totalWeight;
        this.shippingAddress = shippingAddress;
    }

    public Customer getCustomer() { return customer; }
    public BigDecimal getOrderValue() { return orderValue; }
    public BigDecimal getTotalWeight() { return totalWeight; }
    public Address getShippingAddress() { return shippingAddress; }
}

/**
 * Adres dostawy
 */
class Address {
    private final String street;
    private final String city;
    private final String postalCode;
    private final String country;

    public Address(String street, String city, String postalCode, String country) {
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }

    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }

    public boolean isInPoland() {
        return "PL".equals(country);
    }
}

