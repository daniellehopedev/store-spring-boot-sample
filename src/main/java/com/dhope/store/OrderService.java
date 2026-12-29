package com.dhope.store;

public class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        // StripePaymentService paymentService = new StripePaymentService();
        paymentService.processPayment(10.50);
    }
}
