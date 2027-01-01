package com.flipkart.shopping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flipkart.payment.Payment;

@Component
public class Shopping {

    private Payment payment;

    @Autowired
    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void doShopping() {

        boolean status = payment.verifyPayment();

        if (status) {
            System.out.println("Payment Successful!");
        } else {
            System.out.println("Payment Failed!");
        }
    }
}