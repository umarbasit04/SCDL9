package com.uet.billing;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Guided Example: OrderService with Dependency Injection ===");

        OrderService vipService = new OrderService(new VipDiscount());
        System.out.println("VIP total for 1000.0      : " + vipService.calculateTotal(1000.0));

        OrderService holidayService = new OrderService(new HolidayDiscount());
        System.out.println("Holiday total for 1000.0  : " + holidayService.calculateTotal(1000.0));

        try {
            vipService.calculateTotal(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid amount rejected   : " + e.getMessage());
        }

        try {
            new OrderService(null);
        } catch (NullPointerException e) {
            System.out.println("Missing policy rejected   : " + e.getMessage());
        }
    }
}
