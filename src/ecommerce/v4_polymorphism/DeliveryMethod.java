package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * INTERFEJS METODY DOSTAWY
 *
 * Różne metody dostawy implementują ten interfejs,
 * co pozwala na polimorficzne przetwarzanie.
 */
public interface DeliveryMethod {

    /**
     * Oblicza koszt dostawy
     */
    BigDecimal calculateCost(DeliveryContext context);

    /**
     * Zwraca szacowany czas dostawy w dniach
     */
    int getEstimatedDays();

    /**
     * Sprawdza czy dostawa wymaga fizycznej wysyłki
     */
    boolean requiresShipping();

    /**
     * Sprawdza czy metoda dostawy jest dostępna dla danego zamówienia
     */
    boolean isAvailableFor(DeliveryContext context);

    /**
     * Zwraca nazwę metody dostawy do wyświetlenia
     */
    String getDisplayName();
}

