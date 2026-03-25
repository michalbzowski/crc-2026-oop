package ecommerce.v5_inheritance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.List;

/**
 * Przykład użycia dziedziczenia w praktyce
 *
 * Pokazuje jak polimorfizm z dziedziczenia pozwala na jednolite
 * traktowanie różnych typów klientów i produktów.
 */
public class InheritanceDemo {

    public static void main(String[] args) {

        // ==================== TWORZENIE KLIENTÓW ====================

        // Różne typy klientów - wszystkie jako referencja do klasy bazowej Customer
        Customer regularCustomer = new RegularCustomer(
            1L, "jan@example.com", "123456789", "PL",
            "card_token_123", new BigDecimal("0"), 100
        );

        Customer premiumCustomer = new PremiumCustomer(
            2L, "anna@example.com", "987654321", "PL",
            "card_token_456", new BigDecimal("50"), 500
        );

        Customer vipCustomer = new VipCustomer(
            3L, "ceo@company.com", "111222333", "PL",
            "card_token_789", new BigDecimal("1000"), 2000,
            "Marek Kowalski", "+48 600 100 200"
        );

        // Lista klientów - polimorfizm w akcji!
        List<Customer> customers = Arrays.asList(regularCustomer, premiumCustomer, vipCustomer);

        System.out.println("=== DEMONSTRACJA DZIEDZICZENIA - KLIENCI ===\n");

        BigDecimal orderValue = new BigDecimal("200");

        for (Customer customer : customers) {
            // Wywołujemy te same metody na różnych typach klientów
            // Każdy typ ma swoją implementację!
            System.out.println("Typ: " + customer.getTypeName());
            System.out.println("  Rabat dla zamówienia " + orderValue + " zł: " +
                    customer.calculateDiscount(orderValue) + " zł");
            System.out.println("  Punkty lojalnościowe: " +
                    customer.calculateLoyaltyPoints(orderValue));
            System.out.println("  Darmowa dostawa standardowa: " +
                    customer.hasFreeStandardDelivery());
            System.out.println();
        }

        // ==================== TWORZENIE PRODUKTÓW ====================

        Product laptop = new PhysicalProduct(
            1L, "Laptop ThinkPad X1", "Profesjonalny laptop biznesowy",
            new BigDecimal("5499.00"),
            new BigDecimal("1.4"), // waga
            new BigDecimal("0.35"), new BigDecimal("0.25"), new BigDecimal("0.02"), // wymiary
            10 // stan magazynowy
        );

        Product ebook = new DigitalProduct(
            2L, "Clean Code - E-book", "Książka o czystym kodzie w formacie PDF",
            new BigDecimal("79.00"),
            "https://downloads.example.com/clean-code.pdf",
            15_000_000L, // 15 MB
            "PDF",
            5 // max pobrań
        );

        Product netflixSub = new SubscriptionProduct(
            3L, "Netflix Premium", "Subskrypcja Netflix na miesiąc",
            new BigDecimal("49.00"),
            Period.ofMonths(1),
            true, // auto-renew
            new BigDecimal("49.00")
        );

        // Lista produktów - znowu polimorfizm!
        List<Product> products = Arrays.asList(laptop, ebook, netflixSub);

        System.out.println("=== DEMONSTRACJA DZIEDZICZENIA - PRODUKTY ===\n");

        for (Product product : products) {
            System.out.println("Produkt: " + product.getName());
            System.out.println("  Typ: " + product.getTypeName());
            System.out.println("  Cena: " + product.getPrice() + " zł");
            System.out.println("  Wymaga dostawy: " + product.requiresShipping());
            System.out.println("  Waga: " + product.getWeight() + " kg");
            System.out.println("  Ma datę wygaśnięcia: " + product.hasExpirationDate());
            System.out.println();
        }

        // ==================== KOSZYK Z RÓŻNYMI PRODUKTAMI ====================

        System.out.println("=== KOSZYK Z RÓŻNYMI TYPAMI PRODUKTÓW ===\n");

        Cart cart = new Cart();
        cart.addItem(laptop, 1);
        cart.addItem(ebook, 2);
        cart.addItem(netflixSub, 1);

        System.out.println("Wartość koszyka: " + cart.calculateSubtotal() + " zł");
        System.out.println("Całkowita waga: " + cart.calculateTotalWeight() + " kg");
        System.out.println("Zawiera produkty fizyczne: " + cart.hasPhysicalProducts());
        System.out.println("Zawiera produkty cyfrowe: " + cart.hasDigitalProducts());
        System.out.println("Zawiera subskrypcje: " + cart.hasSubscriptions());

        // ==================== POLIMORFIZM W PRZETWARZANIU ====================

        System.out.println("\n=== POLIMORFICZNE PRZETWARZANIE ===\n");

        // Ten sam kod obsługuje wszystkie typy klientów i produktów!
        processOrderForCustomer(vipCustomer, cart);
        processOrderForCustomer(regularCustomer, cart);
    }

    /**
     * Przykład metody która polimorficznie obsługuje różne typy klientów
     */
    private static void processOrderForCustomer(Customer customer, Cart cart) {
        BigDecimal subtotal = cart.calculateSubtotal();
        BigDecimal discount = customer.calculateDiscount(subtotal);
        BigDecimal afterDiscount = subtotal.subtract(discount);
        int points = customer.calculateLoyaltyPoints(afterDiscount);

        System.out.println("Przetwarzanie zamówienia dla: " + customer.getTypeName());
        System.out.println("  Wartość: " + subtotal + " zł");
        System.out.println("  Rabat: " + discount + " zł");
        System.out.println("  Po rabacie: " + afterDiscount + " zł");
        System.out.println("  Punkty do naliczenia: " + points);
        System.out.println("  Darmowa dostawa: " + customer.hasFreeStandardDelivery());
        System.out.println();
    }
}

