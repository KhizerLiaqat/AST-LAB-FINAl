package shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private static final Map<String, BigDecimal> PRICES = Map.of(
            "Pen", new BigDecimal("2.00"),
            "Notebook", new BigDecimal("5.00"),
            "Backpack", new BigDecimal("40.00"),
            "Headphones", new BigDecimal("60.00"));
    private static final BigDecimal ZERO = new BigDecimal("0.00");
    private final Map<String, Integer> items = new HashMap<>();
    private String discountCode;

    public void add(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!PRICES.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item");
        }
        int current = quantityOf(item);
        if (quantity > 10 - current) {
            throw new IllegalArgumentException("Maximum 10 units per item");
        }
        items.put(item, current + quantity);
    }

    public void remove(String item) {
        items.remove(item);
    }

    public int quantityOf(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean contains(String item) {
        return items.containsKey(item);
    }

    public BigDecimal subtotal() {
        BigDecimal sum = ZERO;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            sum = sum.add(PRICES.get(entry.getKey()).multiply(BigDecimal.valueOf(entry.getValue())));
        }
        return sum;
    }

    public void applyDiscount(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }
        if ("SAVE20".equals(code) && subtotal().compareTo(new BigDecimal("100.00")) < 0) {
            throw new IllegalArgumentException("SAVE20 requires subtotal of at least $100");
        }
        discountCode = code;
    }

    public BigDecimal discountedSubtotal() {
        BigDecimal subtotal = subtotal();
        BigDecimal multiplier = BigDecimal.ONE;
        if ("SAVE10".equals(discountCode)) {
            multiplier = new BigDecimal("0.90");
        } else if ("SAVE20".equals(discountCode) && subtotal.compareTo(new BigDecimal("100.00")) >= 0) {
            multiplier = new BigDecimal("0.80");
        }
        return subtotal.multiply(multiplier).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal shipping() {
        if (items.isEmpty() || discountedSubtotal().compareTo(new BigDecimal("50.00")) >= 0) {
            return ZERO;
        }
        return new BigDecimal("5.00");
    }

    public BigDecimal total() {
        return discountedSubtotal().add(shipping());
    }
}
