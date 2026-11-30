package com.uet.billing;

// 1. The Strategy Interface (Open for Extension)
public interface DiscountPolicy {
    double apply(double amount);
}
