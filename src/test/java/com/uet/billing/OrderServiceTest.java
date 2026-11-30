package com.uet.billing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class OrderServiceTest {

    @Test
    void calculateTotal_appliesVipDiscount_withoutTouchingDatabase() {
        // Arrange: a concrete VipDiscount (no database, no network, nothing external)
        DiscountPolicy vip = new VipDiscount();
        OrderService service = new OrderService(vip);

        // Act
        double total = service.calculateTotal(1000.0);

        // Assert: 20% off 1000.0 is exactly 800.0
        assertEquals(800.0, total, 0.0001);
    }

    @Test
    void calculateTotal_usesAnyInjectedPolicy_includingAFakeOne() {
        // Arrange: a hand-written fake (a lambda) instead of a real discount class
        DiscountPolicy halfPrice = amount -> amount * 0.5;
        OrderService service = new OrderService(halfPrice);

        // Act
        double total = service.calculateTotal(200.0);

        // Assert
        assertEquals(100.0, total, 0.0001);
    }

    @Test
    void calculateTotal_withHolidayDiscount_needsNoChangeToOrderService() {
        OrderService service = new OrderService(new HolidayDiscount());
        assertEquals(900.0, service.calculateTotal(1000.0), 0.0001);
    }

    @Test
    void calculateTotal_rejectsZeroAmount() {
        OrderService service = new OrderService(new VipDiscount());
        assertThrows(IllegalArgumentException.class, () -> service.calculateTotal(0));
    }

    @Test
    void calculateTotal_rejectsNegativeAmount() {
        OrderService service = new OrderService(new VipDiscount());
        assertThrows(IllegalArgumentException.class, () -> service.calculateTotal(-50));
    }

    @Test
    void constructor_failsFast_whenPolicyIsNull() {
        assertThrows(NullPointerException.class, () -> new OrderService(null));
    }
}
