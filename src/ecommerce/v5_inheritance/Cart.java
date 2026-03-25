package ecommerce.v5_inheritance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Koszyk z użyciem dziedziczenia produktów
 */
public class Cart {
    private final List<CartItem> items = new ArrayList<>();
    private Address shippingAddress;

    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }

    public BigDecimal calculateSubtotal() {
        return items.stream()
                .map(CartItem::calculateTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calculateTotalWeight() {
        // Dzięki dziedziczeniu możemy wywołać getWeight() na każdym produkcie
        // Produkty cyfrowe zwrócą 0, fizyczne - swoją wagę
        return items.stream()
                .map(item -> item.getProduct().getWeight()
                        .multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean hasPhysicalProducts() {
        return items.stream()
                .anyMatch(item -> item.getProduct().requiresShipping());
    }

    public boolean hasDigitalProducts() {
        return items.stream()
                .anyMatch(item -> !item.getProduct().requiresShipping());
    }

    public boolean hasSubscriptions() {
        return items.stream()
                .anyMatch(item -> item.getProduct().hasExpirationDate());
    }

    public void setShippingAddress(Address address) {
        this.shippingAddress = address;
    }

    public List<CartItem> getItems() { return items; }
    public Address getShippingAddress() { return shippingAddress; }
}

class CartItem {
    private final Product product;
    private final int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public BigDecimal calculateTotal() {
        return product.getPrice().multiply(new BigDecimal(quantity));
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
}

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

    public boolean isInPoland() {
        return "PL".equals(country);
    }

    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }
}

