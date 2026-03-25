package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * INTERFEJS STRATEGII RABATOWEJ
 *
 * Różne typy rabatów implementują ten interfejs.
 * Wzorzec Strategy pozwala na łatwe dodawanie nowych typów rabatów.
 */
public interface DiscountStrategy {

    /**
     * Oblicza kwotę rabatu
     */
    BigDecimal calculate(DiscountContext context);

    /**
     * Sprawdza czy rabat może być zastosowany
     */
    boolean isApplicable(DiscountContext context);

    /**
     * Zwraca opis rabatu
     */
    String getDescription();
}

