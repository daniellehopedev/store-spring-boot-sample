package com.dhope.store;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        // SpringApplication.run(StoreApplication.class, args);
        OrderService orderServicePayPal = new OrderService(new PayPalPaymentService());
        OrderService orderServiceStripe = new OrderService(new StripePaymentService());
        orderServicePayPal.placeOrder();
        orderServiceStripe.placeOrder();
    }

}
