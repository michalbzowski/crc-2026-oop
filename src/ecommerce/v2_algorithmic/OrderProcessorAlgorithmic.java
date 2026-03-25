package ecommerce.v2_algorithmic;

/**
 * WERSJA 2: Dekompozycja algorytmiczna
 *
 * Kod podzielony na mniejsze funkcje/metody, ale nadal proceduralny.
 * Każda funkcja odpowiada za jeden krok algorytmu.
 *
 * Zalety:
 * - Łatwiejszy do czytania
 * - Poszczególne kroki można testować
 * - Lepsza organizacja kodu
 *
 * Wady:
 * - Nadal dużo logiki warunkowej
 * - Dane przekazywane między funkcjami jako parametry
 * - Trudne rozszerzanie (dodanie nowej metody płatności = modyfikacja switch/if)
 */
public class OrderProcessorAlgorithmic {

    void processOrder(Long customerId, Object[] cartItems, String paymentType,
                      String deliveryType, String discountCode) {

        // Krok 1: Załaduj dane klienta
        CustomerData customer = loadCustomerData(customerId);

        // Krok 2: Oblicz wartość koszyka
        CartSummary cartSummary = calculateCartSummary(cartItems);

        // Krok 3: Oblicz rabaty
        float discount = calculateDiscount(discountCode, cartSummary.subtotal, customer);
        float afterDiscount = cartSummary.subtotal - discount;

        // Krok 4: Oblicz koszty dostawy
        DeliveryDetails delivery = calculateDelivery(deliveryType, cartSummary.totalWeight, afterDiscount, customer);

        // Krok 5: Oblicz końcową kwotę
        float totalAmount = afterDiscount + delivery.cost;

        // Krok 6: Przetwórz płatność
        PaymentResult payment = processPayment(paymentType, customerId, totalAmount, customer.credit);

        // Krok 7: Walidacja płatności
        validatePayment(payment);

        // Krok 8: Oblicz punkty lojalnościowe
        int loyaltyPoints = calculateLoyaltyPoints(customer.type, totalAmount);

        // Krok 9: Zapisz zamówienie
        Long orderId = saveOrder(customerId, cartItems, totalAmount, payment.transactionId, deliveryType, delivery.estimatedDays);

        // Krok 10: Wyślij powiadomienia
        sendNotifications(customerId, orderId, deliveryType);

        // Krok 11: Aktualizuj dane klienta
        updateCustomer(customerId, loyaltyPoints);
    }

    // ==================== DEKOMPOZYCJA ALGORYTMICZNA ====================

    /**
     * Krok 1: Załaduj dane klienta z bazy danych
     */
    private CustomerData loadCustomerData(Long customerId) {
        // symulacja ładowania z bazy danych
        Object[] raw = loadCustomerFromDb(customerId);
        return new CustomerData(
            (String) raw[0],  // type: "regular", "premium", "vip"
            (float) raw[1],   // credit
            (int) raw[2]      // loyaltyPoints
        );
    }

    /**
     * Krok 2: Oblicz podsumowanie koszyka
     */
    private CartSummary calculateCartSummary(Object[] cartItems) {
        float subtotal = 0;
        float totalWeight = 0;

        for (Object item : cartItems) {
            Object[] itemData = (Object[]) item;
            String productType = (String) itemData[0];
            float price = (float) itemData[1];
            int quantity = (int) itemData[2];
            float weight = (float) itemData[3];

            subtotal += price * quantity;
            if (productType.equals("physical")) {
                totalWeight += weight * quantity;
            }
        }

        return new CartSummary(subtotal, totalWeight);
    }

    /**
     * Krok 3: Oblicz rabat
     */
    private float calculateDiscount(String discountCode, float subtotal, CustomerData customer) {
        float discount = 0;

        // Rabat z kodu
        discount += calculateCodeDiscount(discountCode, subtotal, customer.loyaltyPoints);

        // Rabat za typ klienta
        discount += calculateCustomerTypeDiscount(customer.type, subtotal);

        return discount;
    }

    private float calculateCodeDiscount(String discountCode, float subtotal, int loyaltyPoints) {
        if (discountCode == null || discountCode.isEmpty()) {
            return 0;
        }

        if (discountCode.startsWith("PERCENT")) {
            int percent = Integer.parseInt(discountCode.substring(7));
            return subtotal * percent / 100;
        } else if (discountCode.startsWith("FIXED")) {
            return Float.parseFloat(discountCode.substring(5));
        } else if (discountCode.equals("LOYALTY")) {
            return loyaltyPoints * 0.1f;
        }

        return 0;
    }

    private float calculateCustomerTypeDiscount(String customerType, float subtotal) {
        switch (customerType) {
            case "premium": return subtotal * 0.05f;
            case "vip": return subtotal * 0.10f;
            default: return 0;
        }
    }

    /**
     * Krok 4: Oblicz szczegóły dostawy
     */
    private DeliveryDetails calculateDelivery(String deliveryType, float totalWeight,
                                               float orderValue, CustomerData customer) {
        float cost = calculateBasicDeliveryCost(deliveryType, totalWeight);
        int estimatedDays = calculateEstimatedDays(deliveryType);

        // Darmowa dostawa dla VIP lub dużych zamówień
        if (isEligibleForFreeDelivery(customer.type, orderValue, deliveryType)) {
            cost = 0;
        }

        return new DeliveryDetails(cost, estimatedDays);
    }

    private float calculateBasicDeliveryCost(String deliveryType, float totalWeight) {
        switch (deliveryType) {
            case "standard": return 10 + totalWeight * 0.5f;
            case "express": return 25 + totalWeight * 1.0f;
            case "pickup": return 0;
            case "digital": return 0;
            default: return 0;
        }
    }

    private int calculateEstimatedDays(String deliveryType) {
        switch (deliveryType) {
            case "standard": return 5;
            case "express": return 2;
            case "pickup": return 1;
            case "digital": return 0;
            default: return 7;
        }
    }

    private boolean isEligibleForFreeDelivery(String customerType, float orderValue, String deliveryType) {
        if (deliveryType.equals("express")) {
            return false;
        }
        return customerType.equals("vip") || orderValue > 200;
    }

    /**
     * Krok 6: Przetwórz płatność
     */
    private PaymentResult processPayment(String paymentType, Long customerId,
                                          float amount, float customerCredit) {
        switch (paymentType) {
            case "credit_card":
                return processCreditCardPayment(customerId, amount);
            case "paypal":
                return processPayPalPayment(customerId, amount);
            case "bank_transfer":
                return processBankTransferPayment(customerId, amount);
            case "customer_credit":
                return processCustomerCreditPayment(customerCredit, amount);
            default:
                return new PaymentResult(false, null);
        }
    }

    private PaymentResult processCreditCardPayment(Long customerId, float amount) {
        // symulacja przetwarzania karty kredytowej
        return new PaymentResult(true, "CC_" + System.currentTimeMillis());
    }

    private PaymentResult processPayPalPayment(Long customerId, float amount) {
        // symulacja przetwarzania PayPal
        return new PaymentResult(true, "PP_" + System.currentTimeMillis());
    }

    private PaymentResult processBankTransferPayment(Long customerId, float amount) {
        // symulacja przetwarzania przelewu
        return new PaymentResult(true, "BT_" + System.currentTimeMillis());
    }

    private PaymentResult processCustomerCreditPayment(float customerCredit, float amount) {
        if (customerCredit >= amount) {
            return new PaymentResult(true, "CREDIT_" + System.currentTimeMillis());
        }
        return new PaymentResult(false, null);
    }

    /**
     * Krok 7: Walidacja płatności
     */
    private void validatePayment(PaymentResult payment) {
        if (!payment.success) {
            throw new RuntimeException("Payment failed");
        }
    }

    /**
     * Krok 8: Oblicz punkty lojalnościowe
     */
    private int calculateLoyaltyPoints(String customerType, float totalAmount) {
        switch (customerType) {
            case "regular": return (int) (totalAmount / 10);
            case "premium": return (int) (totalAmount / 5);
            case "vip": return (int) (totalAmount / 3);
            default: return 0;
        }
    }

    /**
     * Krok 10: Wyślij powiadomienia
     */
    private void sendNotifications(Long customerId, Long orderId, String deliveryType) {
        sendOrderConfirmation(customerId, orderId);
        if (deliveryType.equals("standard") || deliveryType.equals("express")) {
            scheduleDelivery(orderId, deliveryType);
        }
    }

    /**
     * Krok 11: Aktualizuj dane klienta
     */
    private void updateCustomer(Long customerId, int loyaltyPoints) {
        updateCustomerLoyaltyPoints(customerId, loyaltyPoints);
    }

    // ==================== STRUKTURY DANYCH ====================

    static class CustomerData {
        final String type;
        final float credit;
        final int loyaltyPoints;

        CustomerData(String type, float credit, int loyaltyPoints) {
            this.type = type;
            this.credit = credit;
            this.loyaltyPoints = loyaltyPoints;
        }
    }

    static class CartSummary {
        final float subtotal;
        final float totalWeight;

        CartSummary(float subtotal, float totalWeight) {
            this.subtotal = subtotal;
            this.totalWeight = totalWeight;
        }
    }

    static class DeliveryDetails {
        final float cost;
        final int estimatedDays;

        DeliveryDetails(float cost, int estimatedDays) {
            this.cost = cost;
            this.estimatedDays = estimatedDays;
        }
    }

    static class PaymentResult {
        final boolean success;
        final String transactionId;

        PaymentResult(boolean success, String transactionId) {
            this.success = success;
            this.transactionId = transactionId;
        }
    }

    // ==================== METODY POMOCNICZE (symulacja) ====================

    private Object[] loadCustomerFromDb(Long customerId) { return new Object[]{"regular", 0f, 0}; }
    private Long saveOrder(Long customerId, Object[] items, float total, String txId, String delivery, int days) { return 1L; }
    private void sendOrderConfirmation(Long customerId, Long orderId) { }
    private void scheduleDelivery(Long orderId, String deliveryType) { }
    private void updateCustomerLoyaltyPoints(Long customerId, int points) { }
}

