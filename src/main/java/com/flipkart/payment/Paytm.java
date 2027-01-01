
package com.flipkart.payment;

public class Paytm implements Payment {

    private String qrCode;
    private String expectedValue;

    public Paytm(String qrCode, String expectedValue) {
        this.qrCode = qrCode;
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean verifyPayment() {

        String value = qrCode.split("#")[1];

        return value.equals(expectedValue);
    }
}
