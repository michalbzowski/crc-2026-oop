package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * WERSJA 4: Polimorfizm - podtypowanie za pomocą interfejsów
 *
 * Główna zasada: Zamiast instrukcji switch/if na typach,
 * definiujemy interfejsy i implementacje.
 *
 * Interfejsy:
 * - PaymentMethod - różne metody płatności
 * - DeliveryMethod - różne metody dostawy
 * - DiscountStrategy - różne strategie rabatowe
 *
 * Zalety:
 * - Otwarte na rozszerzenie, zamknięte na modyfikację (OCP)
 * - Łatwe dodawanie nowych metod płatności/dostawy
 * - Kod jest bardziej elastyczny i testowalny
 * - Brak instrukcji switch/if na typach
 */

// ==================== INTERFEJS METODY PŁATNOŚCI ====================

public interface PaymentMethod {

    /**
     * Przetwarza płatność i zwraca wynik
     */
    PaymentResult process(PaymentContext context);

    /**
     * Sprawdza czy metoda płatności jest dostępna dla danego klienta
     */
    boolean isAvailableFor(Customer customer);

    /**
     * Zwraca nazwę metody płatności do wyświetlenia
     */
    String getDisplayName();
}

