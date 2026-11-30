package com.uet.billing;

/**
 * A NEW discount added later (10% off). OrderService was not touched,
 * which is the Open/Closed Principle in action.
 */
public class HolidayDiscount implements DiscountPolicy {

    @Override
    public double apply(double amount) {
        return amount * 0.90;
    }
}
