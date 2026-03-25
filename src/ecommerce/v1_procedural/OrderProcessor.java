package ecommerce.v1_procedural;

/**
 * WERSJA 1: Kod proceduralny - przed dekompozycją
 *
 * Ten kod pokazuje typowe problemy:
 * - Wszystko w jednej klasie/metodzie
 * - Złożona logika warunkowa
 * - Brak rozdzielenia odpowiedzialności
 * - Trudny w testowaniu i rozszerzaniu
 *
 * Proces: Przetwarzanie zamówienia w sklepie internetowym
 */
public class OrderProcessor {

    void processOrder(Long customerId, Object[] cartItems, String paymentType,
                      String deliveryType, String discountCode) {

        // Ładowanie danych klienta
        Object[] customerData = loadCustomer(customerId);
        String customerType = (String) customerData[0]; // "regular", "premium", "vip"
        float customerCredit = (float) customerData[1];
        int loyaltyPoints = (int) customerData[2];

        // Obliczanie wartości koszyka
        float subtotal = 0;
        float totalWeight = 0;
        for (Object item : cartItems) {
            Object[] itemData = (Object[]) item;
            String productType = (String) itemData[0]; // "physical", "digital", "subscription"
            float price = (float) itemData[1];
            int quantity = (int) itemData[2];
            float weight = (float) itemData[3];

            subtotal += price * quantity;
            if (productType.equals("physical")) {
                totalWeight += weight * quantity;
            }
        }

        // Obliczanie rabatu
        float discount = 0;
        if (discountCode != null && !discountCode.isEmpty()) {
            if (discountCode.startsWith("PERCENT")) {
                int percent = Integer.parseInt(discountCode.substring(7));
                discount = subtotal * percent / 100;
            } else if (discountCode.startsWith("FIXED")) {
                discount = Float.parseFloat(discountCode.substring(5));
            } else if (discountCode.equals("LOYALTY")) {
                discount = loyaltyPoints * 0.1f;
            }
        }

        // Rabat za typ klienta
        if (customerType.equals("premium")) {
            discount += subtotal * 0.05f;
        } else if (customerType.equals("vip")) {
            discount += subtotal * 0.10f;
        }

        float afterDiscount = subtotal - discount;

        // Obliczanie kosztów dostawy
        float deliveryCost = 0;
        int estimatedDays = 0;
        if (deliveryType.equals("standard")) {
            deliveryCost = 10 + totalWeight * 0.5f;
            estimatedDays = 5;
        } else if (deliveryType.equals("express")) {
            deliveryCost = 25 + totalWeight * 1.0f;
            estimatedDays = 2;
        } else if (deliveryType.equals("pickup")) {
            deliveryCost = 0;
            estimatedDays = 1;
        } else if (deliveryType.equals("digital")) {
            deliveryCost = 0;
            estimatedDays = 0;
        }

        // Darmowa dostawa dla VIP lub dużych zamówień
        if (customerType.equals("vip") || afterDiscount > 200) {
            if (!deliveryType.equals("express")) {
                deliveryCost = 0;
            }
        }

        float totalAmount = afterDiscount + deliveryCost;

        // Przetwarzanie płatności
        boolean paymentSuccess = false;
        String transactionId = null;
        if (paymentType.equals("credit_card")) {
            Object[] paymentResult = processCreditCard(customerId, totalAmount);
            paymentSuccess = (boolean) paymentResult[0];
            transactionId = (String) paymentResult[1];
        } else if (paymentType.equals("paypal")) {
            Object[] paymentResult = processPayPal(customerId, totalAmount);
            paymentSuccess = (boolean) paymentResult[0];
            transactionId = (String) paymentResult[1];
        } else if (paymentType.equals("bank_transfer")) {
            Object[] paymentResult = processBankTransfer(customerId, totalAmount);
            paymentSuccess = (boolean) paymentResult[0];
            transactionId = (String) paymentResult[1];
        } else if (paymentType.equals("customer_credit")) {
            if (customerCredit >= totalAmount) {
                paymentSuccess = true;
                transactionId = "CREDIT_" + System.currentTimeMillis();
                // odejmij od kredytu klienta
            }
        }

        if (!paymentSuccess) {
            throw new RuntimeException("Payment failed");
        }

        // Naliczanie punktów lojalnościowych
        int newLoyaltyPoints = 0;
        if (customerType.equals("regular")) {
            newLoyaltyPoints = (int) (totalAmount / 10);
        } else if (customerType.equals("premium")) {
            newLoyaltyPoints = (int) (totalAmount / 5);
        } else if (customerType.equals("vip")) {
            newLoyaltyPoints = (int) (totalAmount / 3);
        }

        // Zapis zamówienia
        Long orderId = saveOrder(customerId, cartItems, totalAmount, transactionId, deliveryType, estimatedDays);

        // Wysyłanie powiadomień
        sendOrderConfirmation(customerId, orderId);
        if (deliveryType.equals("standard") || deliveryType.equals("express")) {
            scheduleDelivery(orderId, deliveryType);
        }

        // Aktualizacja danych klienta
        updateCustomerLoyaltyPoints(customerId, newLoyaltyPoints);
    }

    // Metody pomocnicze (symulacja)
    private Object[] loadCustomer(Long customerId) { return null; }
    private Object[] processCreditCard(Long customerId, float amount) { return null; }
    private Object[] processPayPal(Long customerId, float amount) { return null; }
    private Object[] processBankTransfer(Long customerId, float amount) { return null; }
    private Long saveOrder(Long customerId, Object[] items, float total, String txId, String delivery, int days) { return null; }
    private void sendOrderConfirmation(Long customerId, Long orderId) { }
    private void scheduleDelivery(Long orderId, String deliveryType) { }
    private void updateCustomerLoyaltyPoints(Long customerId, int points) { }
}

