package com.uet.billing;

import java.util.Objects;

// 3. Refactored Service (Closed for Modification)
public class OrderService {

    private final DiscountPolicy discountPolicy;   // Injected via DI

    public OrderService(DiscountPolicy discountPolicy) {
        // Defensive Programming: Fail Fast
        this.discountPolicy = Objects.requireNonNull(discountPolicy, "Discount policy required");
    }

    public double calculateTotal(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        return discountPolicy.apply(amount);
    }
}
