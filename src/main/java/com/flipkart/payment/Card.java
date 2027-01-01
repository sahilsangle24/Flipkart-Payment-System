package com.flipkart.payment;

public class Card implements Payment{
	
	private String bankName;
	private String expectedBank;
	private String cardNumber;
	
	
	public Card(String bankName, String expectedBank, String cardNumber) {
	    this.bankName = bankName;
	    this.expectedBank = expectedBank;
	    this.cardNumber = cardNumber;
	}
	
	 @Override
	    public boolean verifyPayment() {

	        boolean bankCheck = bankName.equals(expectedBank);

	        boolean cardCheck = cardNumber.length() == 16;

	        return bankCheck && cardCheck;
	    }
	

}
