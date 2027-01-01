package com.flipkart.payment;

public class PhonePe implements Payment {

    private String qrCode;
    private String expectedValue;

    public PhonePe(String qrCode, String expectedValue) {
        this.qrCode = qrCode;
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean verifyPayment() {

        String value = qrCode.split("#")[1];

        return value.equals(expectedValue);
    }
}