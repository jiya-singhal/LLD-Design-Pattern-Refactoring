package com.example.orders;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Order {
    private final String id;
    private final String customerEmail;
    private final List<OrderLine> lines;
    private final Integer discountPercent; // nullable
    private final boolean expedited;
    private final String notes;

    private Order(Builder b) {
        this.id = b.id;
        this.customerEmail = b.customerEmail;
        // defensive copy + unmodifiable
        this.lines = Collections.unmodifiableList(new ArrayList<>(b.lines));
        this.discountPercent = b.discountPercent;
        this.expedited = b.expedited;
        this.notes = b.notes;
    }

    // Getters only
    public String getId() { return id; }
    public String getCustomerEmail() { return customerEmail; }
    public List<OrderLine> getLines() { return lines; }
    public Integer getDiscountPercent() { return discountPercent; }
    public boolean isExpedited() { return expedited; }
    public String getNotes() { return notes; }

    public int totalBeforeDiscount() {
        int sum = 0;
        for (OrderLine l : lines) sum += l.getQuantity() * l.getUnitPriceCents();
        return sum;
    }

    public int totalAfterDiscount() {
        int base = totalBeforeDiscount();
        if (discountPercent == null) return base;
        return base - (base * discountPercent / 100);
    }

    // --- Builder ---
    public static class Builder {
        private final String id;
        private final String customerEmail;
        private final List<OrderLine> lines = new ArrayList<>();
        private Integer discountPercent;
        private boolean expedited;
        private String notes;

        public Builder(String id, String customerEmail, List<OrderLine> initialLines) {
            if (id == null || id.isBlank()) throw new IllegalArgumentException("id required");
            if (!PricingRules.isValidEmail(customerEmail)) throw new IllegalArgumentException("invalid email");
            if (initialLines == null || initialLines.isEmpty())
                throw new IllegalArgumentException("must have at least one line");

            this.id = id;
            this.customerEmail = customerEmail;
            this.lines.addAll(initialLines);
        }

        public Builder discountPercent(Integer discountPercent) {
            if (!PricingRules.isValidDiscount(discountPercent)) {
                throw new IllegalArgumentException("discount must be 0..100");
            }
            this.discountPercent = discountPercent;
            return this;
        }

        public Builder expedited(boolean expedited) {
            this.expedited = expedited;
            return this;
        }

        public Builder notes(String notes) {
            this.notes = notes;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}
