
package com.flipkart.payment;

public class GPay implements Payment {

    private String qrCode;
    private String expectedValue;

    public GPay(String qrCode, String expectedValue) {
        this.qrCode = qrCode;
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean verifyPayment() {

        String value = qrCode.split("#")[1];

        return value.equals(expectedValue);
    }
}
