package com.uet.billing;

// 2. Concrete Strategy
public class VipDiscount implements DiscountPolicy {

    @Override
    public double apply(double amount) {
        return amount * 0.80;
    }
}
