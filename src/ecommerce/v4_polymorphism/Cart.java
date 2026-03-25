package ecommerce.v4_polymorphism;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Koszyk zakupów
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
        return items.stream()
                .filter(item -> item.getProduct().isPhysical())
                .map(item -> item.getProduct().getWeight()
                        .multiply(new BigDecimal(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void setShippingAddress(Address address) {
        this.shippingAddress = address;
    }

    public List<CartItem> getItems() { return items; }
    public Address getShippingAddress() { return shippingAddress; }
}

/**
 * Pozycja w koszyku
 */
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

/**
 * Produkt
 */
class Product {
    private final Long id;
    private final String name;
    private final ProductType type;
    private final BigDecimal price;
    private final BigDecimal weight;

    public Product(Long id, String name, ProductType type, BigDecimal price, BigDecimal weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.weight = weight;
    }

    public boolean isPhysical() {
        return type == ProductType.PHYSICAL;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public ProductType getType() { return type; }
    public BigDecimal getPrice() { return price; }
    public BigDecimal getWeight() { return weight; }
}

enum ProductType {
    PHYSICAL,
    DIGITAL,
    SUBSCRIPTION
}

