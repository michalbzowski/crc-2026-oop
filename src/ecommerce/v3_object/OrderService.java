package ecommerce.v3_object;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * WERSJA 3: Dekompozycja obiektowa / aktorowa
 *
 * Kod podzielony na obiekty domenowe, gdzie każdy obiekt
 * ma swoje dane i zachowania. Obiekty współpracują ze sobą.
 *
 * Aktorzy/Obiekty:
 * - Customer (Klient) - posiada dane klienta, oblicza rabaty i punkty
 * - Cart (Koszyk) - zawiera produkty, oblicza wartość
 * - Product (Produkt) - pojedynczy produkt z ceną i wagą
 * - Order (Zamówienie) - reprezentuje złożone zamówienie
 * - DiscountCode (Kod rabatowy) - oblicza rabat z kodu
 * - Delivery (Dostawa) - oblicza koszty i czas dostawy
 * - Payment (Płatność) - przetwarza płatność
 *
 * Zalety:
 * - Enkapsulacja danych i logiki
 * - Obiekty łatwe do testowania jednostkowego
 * - Lepsze modelowanie domeny biznesowej
 *
 * Wady:
 * - Nadal używa flag (customerType jako String)
 * - Brak polimorfizmu - logika warunkowa w obiektach
 */
public class OrderService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public OrderService(CustomerRepository customerRepository,
                        OrderRepository orderRepository,
                        NotificationService notificationService) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public Order processOrder(Long customerId, Cart cart, String paymentType,
                               String deliveryType, String discountCode) {

        // Załaduj klienta
        Customer customer = customerRepository.findById(customerId);

        // Oblicz wartość koszyka
        BigDecimal subtotal = cart.calculateSubtotal();
        BigDecimal totalWeight = cart.calculateTotalWeight();

        // Oblicz rabaty
        DiscountCode discount = new DiscountCode(discountCode);
        BigDecimal discountAmount = discount.calculate(subtotal, customer);
        BigDecimal customerDiscount = customer.calculateDiscount(subtotal);
        BigDecimal afterDiscount = subtotal.subtract(discountAmount).subtract(customerDiscount);

        // Oblicz dostawę
        Delivery delivery = new Delivery(deliveryType);
        BigDecimal deliveryCost = delivery.calculateCost(totalWeight, afterDiscount, customer);
        int estimatedDays = delivery.getEstimatedDays();

        // Oblicz końcową kwotę
        BigDecimal totalAmount = afterDiscount.add(deliveryCost);

        // Przetwórz płatność
        Payment payment = new Payment(paymentType);
        PaymentResult result = payment.process(customer, totalAmount);
        result.validate();

        // Utwórz zamówienie
        Order order = new Order(customer, cart, totalAmount, result.getTransactionId(),
                                delivery, estimatedDays);
        orderRepository.save(order);

        // Nalicz punkty lojalnościowe
        int loyaltyPoints = customer.calculateLoyaltyPoints(totalAmount);
        customer.addLoyaltyPoints(loyaltyPoints);
        customerRepository.save(customer);

        // Wyślij powiadomienia
        notificationService.sendOrderConfirmation(customer, order);
        if (delivery.requiresShipping()) {
            notificationService.scheduleDelivery(order);
        }

        return order;
    }
}

// ==================== OBIEKTY DOMENOWE ====================

class Customer {
    private final Long id;
    private String type; // "regular", "premium", "vip"
    private BigDecimal credit;
    private int loyaltyPoints;

    public Customer(Long id, String type, BigDecimal credit, int loyaltyPoints) {
        this.id = id;
        this.type = type;
        this.credit = credit;
        this.loyaltyPoints = loyaltyPoints;
    }

    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        switch (type) {
            case "premium": return subtotal.multiply(new BigDecimal("0.05"));
            case "vip": return subtotal.multiply(new BigDecimal("0.10"));
            default: return BigDecimal.ZERO;
        }
    }

    public int calculateLoyaltyPoints(BigDecimal totalAmount) {
        switch (type) {
            case "regular": return totalAmount.divide(new BigDecimal("10")).intValue();
            case "premium": return totalAmount.divide(new BigDecimal("5")).intValue();
            case "vip": return totalAmount.divide(new BigDecimal("3")).intValue();
            default: return 0;
        }
    }

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
    }

    public boolean isVip() { return "vip".equals(type); }
    public Long getId() { return id; }
    public String getType() { return type; }
    public BigDecimal getCredit() { return credit; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
}

class Cart {
    private final List<CartItem> items = new ArrayList<>();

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

    public List<CartItem> getItems() { return items; }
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

class Product {
    private final Long id;
    private final String name;
    private final String type; // "physical", "digital", "subscription"
    private final BigDecimal price;
    private final BigDecimal weight;

    public Product(Long id, String name, String type, BigDecimal price, BigDecimal weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.weight = weight;
    }

    public boolean isPhysical() { return "physical".equals(type); }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public BigDecimal getPrice() { return price; }
    public BigDecimal getWeight() { return weight; }
}

class DiscountCode {
    private final String code;

    public DiscountCode(String code) {
        this.code = code;
    }

    public BigDecimal calculate(BigDecimal subtotal, Customer customer) {
        if (code == null || code.isEmpty()) {
            return BigDecimal.ZERO;
        }

        if (code.startsWith("PERCENT")) {
            int percent = Integer.parseInt(code.substring(7));
            return subtotal.multiply(new BigDecimal(percent)).divide(new BigDecimal("100"));
        } else if (code.startsWith("FIXED")) {
            return new BigDecimal(code.substring(5));
        } else if (code.equals("LOYALTY")) {
            return new BigDecimal(customer.getLoyaltyPoints()).multiply(new BigDecimal("0.1"));
        }

        return BigDecimal.ZERO;
    }
}

class Delivery {
    private final String type; // "standard", "express", "pickup", "digital"

    public Delivery(String type) {
        this.type = type;
    }

    public BigDecimal calculateCost(BigDecimal totalWeight, BigDecimal orderValue, Customer customer) {
        BigDecimal baseCost = calculateBaseCost(totalWeight);

        if (isEligibleForFreeDelivery(orderValue, customer)) {
            return BigDecimal.ZERO;
        }

        return baseCost;
    }

    private BigDecimal calculateBaseCost(BigDecimal totalWeight) {
        switch (type) {
            case "standard":
                return new BigDecimal("10").add(totalWeight.multiply(new BigDecimal("0.5")));
            case "express":
                return new BigDecimal("25").add(totalWeight.multiply(new BigDecimal("1.0")));
            case "pickup":
            case "digital":
                return BigDecimal.ZERO;
            default:
                return BigDecimal.ZERO;
        }
    }

    private boolean isEligibleForFreeDelivery(BigDecimal orderValue, Customer customer) {
        if ("express".equals(type)) {
            return false;
        }
        return customer.isVip() || orderValue.compareTo(new BigDecimal("200")) > 0;
    }

    public int getEstimatedDays() {
        switch (type) {
            case "standard": return 5;
            case "express": return 2;
            case "pickup": return 1;
            case "digital": return 0;
            default: return 7;
        }
    }

    public boolean requiresShipping() {
        return "standard".equals(type) || "express".equals(type);
    }

    public String getType() { return type; }
}

class Payment {
    private final String type; // "credit_card", "paypal", "bank_transfer", "customer_credit"

    public Payment(String type) {
        this.type = type;
    }

    public PaymentResult process(Customer customer, BigDecimal amount) {
        switch (type) {
            case "credit_card":
                return processCreditCard(amount);
            case "paypal":
                return processPayPal(amount);
            case "bank_transfer":
                return processBankTransfer(amount);
            case "customer_credit":
                return processCustomerCredit(customer, amount);
            default:
                return new PaymentResult(false, null);
        }
    }

    private PaymentResult processCreditCard(BigDecimal amount) {
        // symulacja
        return new PaymentResult(true, "CC_" + System.currentTimeMillis());
    }

    private PaymentResult processPayPal(BigDecimal amount) {
        // symulacja
        return new PaymentResult(true, "PP_" + System.currentTimeMillis());
    }

    private PaymentResult processBankTransfer(BigDecimal amount) {
        // symulacja
        return new PaymentResult(true, "BT_" + System.currentTimeMillis());
    }

    private PaymentResult processCustomerCredit(Customer customer, BigDecimal amount) {
        if (customer.getCredit().compareTo(amount) >= 0) {
            return new PaymentResult(true, "CREDIT_" + System.currentTimeMillis());
        }
        return new PaymentResult(false, null);
    }
}

class PaymentResult {
    private final boolean success;
    private final String transactionId;

    public PaymentResult(boolean success, String transactionId) {
        this.success = success;
        this.transactionId = transactionId;
    }

    public void validate() {
        if (!success) {
            throw new PaymentFailedException("Payment failed");
        }
    }

    public boolean isSuccess() { return success; }
    public String getTransactionId() { return transactionId; }
}

class PaymentFailedException extends RuntimeException {
    public PaymentFailedException(String message) {
        super(message);
    }
}

class Order {
    private Long id;
    private final Customer customer;
    private final Cart cart;
    private final BigDecimal totalAmount;
    private final String transactionId;
    private final Delivery delivery;
    private final int estimatedDays;

    public Order(Customer customer, Cart cart, BigDecimal totalAmount,
                 String transactionId, Delivery delivery, int estimatedDays) {
        this.customer = customer;
        this.cart = cart;
        this.totalAmount = totalAmount;
        this.transactionId = transactionId;
        this.delivery = delivery;
        this.estimatedDays = estimatedDays;
    }

    public void setId(Long id) { this.id = id; }
    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Cart getCart() { return cart; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public String getTransactionId() { return transactionId; }
    public Delivery getDelivery() { return delivery; }
    public int getEstimatedDays() { return estimatedDays; }
}

// ==================== REPOZYTORIA I SERWISY (interfejsy) ====================

interface CustomerRepository {
    Customer findById(Long id);
    void save(Customer customer);
}

interface OrderRepository {
    void save(Order order);
}

interface NotificationService {
    void sendOrderConfirmation(Customer customer, Order order);
    void scheduleDelivery(Order order);
}

