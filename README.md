# E-commerce Order Processing - Materiały Szkoleniowe OOP

Ten projekt demonstruje ewolucję kodu od prostego, proceduralnego rozwiązania do w pełni obiektowego z wykorzystaniem polimorfizmu i dziedziczenia.

## Domena: Sklep Internetowy

Wybrany proces: **Przetwarzanie zamówienia** (Order Processing)

Proces obejmuje:
- Obliczanie wartości koszyka
- Obliczanie rabatów (kody rabatowe, rabaty za typ klienta)
- Obliczanie kosztów dostawy
- Przetwarzanie płatności
- Naliczanie punktów lojalnościowych
- Wysyłanie powiadomień

---

## Struktura projektu

```
src/ecommerce/
├── v1_procedural/          # Wersja 1: Kod proceduralny
├── v2_algorithmic/         # Wersja 2: Dekompozycja algorytmiczna
├── v3_object/              # Wersja 3: Dekompozycja obiektowa
├── v4_polymorphism/        # Wersja 4: Polimorfizm (interfejsy)
└── v5_inheritance/         # Wersja 5: Dziedziczenie
```

---

## Wersja 1: Kod Proceduralny (`v1_procedural`)

**Plik:** `OrderProcessor.java`

### Charakterystyka:
- Cały kod w jednej metodzie `processOrder()`
- Wszystkie dane przekazywane jako `Object[]`
- Dużo instrukcji `if/else` i `switch`
- Logika warunkowa oparta na stringach (`"premium"`, `"vip"`, `"credit_card"`)

### Problemy:
- ❌ Trudny do testowania
- ❌ Trudny do rozszerzania (dodanie nowej metody płatności = zmiana w wielu miejscach)
- ❌ Brak enkapsulacji
- ❌ Naruszenie zasady Single Responsibility

### Przykład problematycznego kodu:
```java
if (paymentType.equals("credit_card")) {
    // ...
} else if (paymentType.equals("paypal")) {
    // ...
} else if (paymentType.equals("bank_transfer")) {
    // ...
}
```

---

## Wersja 2: Dekompozycja Algorytmiczna (`v2_algorithmic`)

**Plik:** `OrderProcessorAlgorithmic.java`

### Charakterystyka:
- Podział na mniejsze metody - każda odpowiada za jeden krok
- Wprowadzenie prostych klas danych (DTO): `CustomerData`, `CartSummary`, `PaymentResult`
- Kod łatwiejszy do czytania i debugowania

### Kroki algorytmu:
1. `loadCustomerData()` - załaduj dane klienta
2. `calculateCartSummary()` - oblicz podsumowanie koszyka
3. `calculateDiscount()` - oblicz rabaty
4. `calculateDelivery()` - oblicz dostawę
5. `processPayment()` - przetwórz płatność
6. `calculateLoyaltyPoints()` - oblicz punkty
7. `saveOrder()` - zapisz zamówienie
8. `sendNotifications()` - wyślij powiadomienia

### Zalety:
- ✅ Łatwiejsze testowanie poszczególnych kroków
- ✅ Lepsza czytelność
- ✅ Możliwość ponownego użycia metod

### Wady:
- ❌ Nadal dużo `switch/if` w metodach
- ❌ Dane i logika rozdzielone
- ❌ Trudne rozszerzanie

---

## Wersja 3: Dekompozycja Obiektowa (`v3_object`)

**Plik:** `OrderService.java` (oraz klasy domenowe w tym samym pliku)

### Charakterystyka:
- Podział na obiekty domenowe: `Customer`, `Cart`, `Product`, `Order`, `Payment`, `Delivery`
- Każdy obiekt ma swoje dane i zachowania
- Obiekty współpracują ze sobą

### Aktorzy/Obiekty:
| Obiekt | Odpowiedzialność |
|--------|------------------|
| `Customer` | Dane klienta, obliczanie rabatów i punktów |
| `Cart` | Lista produktów, obliczanie wartości |
| `Product` | Informacje o produkcie |
| `Order` | Reprezentacja zamówienia |
| `Payment` | Przetwarzanie płatności |
| `Delivery` | Obliczanie kosztów dostawy |
| `DiscountCode` | Obliczanie rabatu z kodu |

### Zalety:
- ✅ Enkapsulacja danych i logiki
- ✅ Obiekty łatwe do testowania jednostkowego
- ✅ Lepsze modelowanie domeny biznesowej

### Wady:
- ❌ Nadal używa flag (np. `customerType` jako String)
- ❌ Logika warunkowa w metodach obiektów
- ❌ Brak polimorfizmu

---

## Wersja 4: Polimorfizm - Interfejsy (`v4_polymorphism`)

### Pliki:
- `PaymentMethod.java` - interfejs metod płatności
- `CreditCardPayment.java`, `PayPalPayment.java`, `BlikPayment.java`, `CustomerCreditPayment.java`
- `DeliveryMethod.java` - interfejs metod dostawy
- `StandardDelivery.java`, `ExpressDelivery.java`, `PickupDelivery.java`, `DigitalDelivery.java`
- `DiscountStrategy.java` - interfejs strategii rabatowych
- `PercentageDiscount.java`, `FixedAmountDiscount.java`, `LoyaltyPointsDiscount.java`
- `OrderService.java` - główny serwis

### Kluczowa zasada:
**Zamiast instrukcji `switch/if` na typach, definiujemy interfejsy i implementacje!**

### Interfejs PaymentMethod:
```java
public interface PaymentMethod {
    PaymentResult process(PaymentContext context);
    boolean isAvailableFor(Customer customer);
    String getDisplayName();
}
```

### Użycie w OrderService (brak switch!):
```java
public Order processOrder(..., PaymentMethod paymentMethod, ...) {
    // Nie wiemy czy to karta, PayPal czy BLIK!
    PaymentResult result = paymentMethod.process(context);
    // Polimorfizm obsługuje różnice
}
```

### Zalety:
- ✅ **Open/Closed Principle** - otwarty na rozszerzenia, zamknięty na modyfikacje
- ✅ Łatwe dodawanie nowych metod płatności/dostawy bez zmiany istniejącego kodu
- ✅ Wysoka testowalność (łatwe mockowanie)
- ✅ Brak instrukcji switch/if na typach

### Dodanie nowej metody płatności (np. BLIK):
```java
public class BlikPayment implements PaymentMethod {
    @Override
    public PaymentResult process(PaymentContext context) {
        // implementacja
    }
    // ... pozostałe metody
}
```
**Nie trzeba modyfikować żadnego istniejącego kodu!**

---

## Wersja 5: Dziedziczenie (`v5_inheritance`)

### Hierarchia klientów:
```
Customer (abstract)
├── RegularCustomer
├── PremiumCustomer
└── VipCustomer
```

### Hierarchia produktów:
```
Product (abstract)
├── PhysicalProduct
├── DigitalProduct
└── SubscriptionProduct
```

### Pliki:
- `Customer.java` - abstrakcyjna klasa bazowa
- `RegularCustomer.java`, `PremiumCustomer.java`, `VipCustomer.java`
- `Product.java` - abstrakcyjna klasa bazowa
- `PhysicalProduct.java`, `DigitalProduct.java`, `SubscriptionProduct.java`
- `InheritanceDemo.java` - demonstracja użycia

### Metody abstrakcyjne w Customer:
```java
public abstract class Customer {
    public abstract BigDecimal calculateDiscount(BigDecimal subtotal);
    public abstract int calculateLoyaltyPoints(BigDecimal totalAmount);
    public abstract boolean hasFreeStandardDelivery();
}
```

### Implementacja w VipCustomer:
```java
public class VipCustomer extends Customer {
    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        return subtotal.multiply(new BigDecimal("0.10")); // 10%
    }
    
    @Override
    public boolean hasFreeStandardDelivery() {
        return true; // VIP zawsze ma darmową dostawę
    }
}
```

### Zalety:
- ✅ Wspólna logika w klasie bazowej
- ✅ Specyficzne zachowania w klasach pochodnych
- ✅ Polimorfizm z dziedziczenia

### Wady:
- ⚠️ Sztywna hierarchia - trudno zmienić typ w runtime
- ⚠️ Problem z wielokrotnym dziedziczeniem
- ⚠️ **Preferuj kompozycję nad dziedziczenie!**

---

## Porównanie podejść

| Aspekt | v1 Procedural | v2 Algorithmic | v3 Object | v4 Polymorphism | v5 Inheritance |
|--------|---------------|----------------|-----------|-----------------|----------------|
| Czytelność | ❌ Niska | ✅ Średnia | ✅ Wysoka | ✅ Wysoka | ✅ Wysoka |
| Testowalność | ❌ Trudna | ⚠️ Średnia | ✅ Dobra | ✅ Bardzo dobra | ✅ Dobra |
| Rozszerzalność | ❌ Trudna | ❌ Trudna | ⚠️ Średnia | ✅ Łatwa | ⚠️ Średnia |
| OCP | ❌ Nie | ❌ Nie | ❌ Nie | ✅ Tak | ⚠️ Częściowo |
| Switch/If | ❌ Dużo | ❌ Dużo | ⚠️ Mniej | ✅ Brak | ✅ Brak |

---

## Kiedy używać jakiego podejścia?

### Dekompozycja algorytmiczna (v2):
- Proste skrypty
- Przetwarzanie danych
- Gdy logika jest sekwencyjna i rzadko się zmienia

### Dekompozycja obiektowa (v3):
- Gdy masz wyraźne byty domenowe
- Gdy chcesz enkapsulować dane z zachowaniami
- Standardowe aplikacje biznesowe

### Polimorfizm/Interfejsy (v4):
- Gdy masz wiele wariantów tego samego zachowania
- Gdy spodziewasz się częstego dodawania nowych wariantów
- Systemy pluginów, strategie, metody płatności/dostawy

### Dziedziczenie (v5):
- Gdy masz wyraźną hierarchię "jest" (is-a)
- Gdy klasy pochodne rozszerzają funkcjonalność bazową
- **Używaj ostrożnie!** Preferuj kompozycję.

---

## Uruchomienie demonstracji

```bash
cd src
javac ecommerce/v5_inheritance/*.java
java ecommerce.v5_inheritance.InheritanceDemo
```

---

## Autor

Materiały szkoleniowe do kursu OOP.

