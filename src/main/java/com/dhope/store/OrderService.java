package com.dhope.store;

public class OrderService {
    public void placeOrder() {
        StripePaymentService paymentService = new StripePaymentService();
        paymentService.processPayment(10.50);
    }
}
