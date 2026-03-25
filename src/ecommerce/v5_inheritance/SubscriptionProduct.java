package ecommerce.v5_inheritance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

/**
 * Subskrypcja - produkt z okresowym dostępem
 */
public class SubscriptionProduct extends Product {

    private final Period subscriptionPeriod; // np. 1 miesiąc, 1 rok
    private final boolean autoRenew;
    private final BigDecimal renewalPrice;

    public SubscriptionProduct(Long id, String name, String description, BigDecimal price,
                                Period subscriptionPeriod, boolean autoRenew,
                                BigDecimal renewalPrice) {
        super(id, name, description, price);
        this.subscriptionPeriod = subscriptionPeriod;
        this.autoRenew = autoRenew;
        this.renewalPrice = renewalPrice;
    }

    @Override
    public boolean requiresShipping() {
        return false;
    }

    @Override
    public BigDecimal getWeight() {
        return BigDecimal.ZERO;
    }

    @Override
    public String getTypeName() {
        return "Subskrypcja";
    }

    @Override
    public boolean hasExpirationDate() {
        return true; // Subskrypcje wygasają
    }

    // Metody specyficzne dla subskrypcji

    public LocalDate calculateExpirationDate(LocalDate startDate) {
        return startDate.plus(subscriptionPeriod);
    }

    public String getSubscriptionPeriodDescription() {
        int months = subscriptionPeriod.getMonths();
        int years = subscriptionPeriod.getYears();

        if (years > 0) {
            return years + " " + (years == 1 ? "rok" : "lat/lata");
        } else {
            return months + " " + (months == 1 ? "miesiąc" : "miesięcy");
        }
    }

    public Period getSubscriptionPeriod() { return subscriptionPeriod; }
    public boolean isAutoRenew() { return autoRenew; }
    public BigDecimal getRenewalPrice() { return renewalPrice; }
}

