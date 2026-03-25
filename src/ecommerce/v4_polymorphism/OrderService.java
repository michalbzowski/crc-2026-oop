package ecommerce.v4_polymorphism;

import java.math.BigDecimal;
import java.util.List;

/**
 * WERSJA 4: Główny serwis zamówień z polimorfizmem
 *
 * Zauważ: Brak instrukcji switch/if na typach płatności czy dostawy!
 * Wszystko jest obsługiwane przez polimorfizm interfejsów.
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

    /**
     * Przetwarza zamówienie używając polimorficznych metod płatności i dostawy.
     *
     * KLUCZOWA RÓŻNICA: Metody płatności i dostawy są przekazywane jako interfejsy,
     * więc kod nie wie z jaką konkretną implementacją pracuje!
     */
    public Order processOrder(Long customerId,
                               Cart cart,
                               PaymentMethod paymentMethod,
                               DeliveryMethod deliveryMethod,
                               List<DiscountStrategy> discounts) {

        // 1. Załaduj klienta
        Customer customer = customerRepository.findById(customerId);

        // 2. Oblicz wartość koszyka
        BigDecimal subtotal = cart.calculateSubtotal();
        BigDecimal totalWeight = cart.calculateTotalWeight();

        // 3. Oblicz rabaty (polimorficznie!)
        DiscountContext discountContext = new DiscountContext(customer, subtotal, null);
        BigDecimal totalDiscount = calculateTotalDiscount(discounts, discountContext);

        // Dodaj rabat za typ klienta
        totalDiscount = totalDiscount.add(customer.getType().calculateDiscount(subtotal));

        BigDecimal afterDiscount = subtotal.subtract(totalDiscount);

        // 4. Oblicz koszty dostawy (polimorficznie!)
        DeliveryContext deliveryContext = new DeliveryContext(
            customer, afterDiscount, totalWeight, cart.getShippingAddress()
        );
        BigDecimal deliveryCost = deliveryMethod.calculateCost(deliveryContext);

        // 5. Oblicz końcową kwotę
        BigDecimal totalAmount = afterDiscount.add(deliveryCost);

        // 6. Przetwórz płatność (polimorficznie!)
        String orderId = generateOrderId();
        PaymentContext paymentContext = new PaymentContext(customer, totalAmount, orderId);

        // Sprawdź dostępność metody płatności
        if (!paymentMethod.isAvailableFor(customer)) {
            throw new PaymentMethodNotAvailableException(
                "Metoda płatności " + paymentMethod.getDisplayName() + " nie jest dostępna"
            );
        }

        PaymentResult paymentResult = paymentMethod.process(paymentContext);
        paymentResult.validate();

        // 7. Utwórz zamówienie
        Order order = new Order(
            orderId,
            customer,
            cart,
            totalAmount,
            totalDiscount,
            deliveryCost,
            paymentResult.getTransactionId(),
            deliveryMethod.getDisplayName(),
            deliveryMethod.getEstimatedDays()
        );
        orderRepository.save(order);

        // 8. Nalicz punkty lojalnościowe
        int loyaltyPoints = customer.getType().calculateLoyaltyPoints(totalAmount);
        customer.addLoyaltyPoints(loyaltyPoints);
        customerRepository.save(customer);

        // 9. Wyślij powiadomienia
        notificationService.sendOrderConfirmation(customer, order);
        if (deliveryMethod.requiresShipping()) {
            notificationService.scheduleDelivery(order);
        }

        return order;
    }

    /**
     * Oblicza sumę wszystkich rabatów (polimorficznie)
     */
    private BigDecimal calculateTotalDiscount(List<DiscountStrategy> discounts,
                                               DiscountContext context) {
        return discounts.stream()
                .filter(d -> d.isApplicable(context))
                .map(d -> d.calculate(context))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private String generateOrderId() {
        return "ORD_" + System.currentTimeMillis();
    }
}

// Wyjątek dla niedostępnej metody płatności
class PaymentMethodNotAvailableException extends RuntimeException {
    public PaymentMethodNotAvailableException(String message) {
        super(message);
    }
}

