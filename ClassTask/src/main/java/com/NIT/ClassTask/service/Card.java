package com.NIT.ClassTask.service;

import com.NIT.ClassTask.validation.BeanValidator;

public class Card implements IPayment {

    private String cardNumber;
    private String cardName;

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = BeanValidator.requireDigits(cardNumber, 10, "cardNumber");
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = BeanValidator.requireNonBlank(cardName, "cardName");
    }

    @Override
    public boolean verifyPayment() {
        return cardName != null && !cardName.isBlank()
                && cardNumber != null && cardNumber.matches("\\d{10,}");
    }

    @Override
    public String processPayment(double amount) {
        double validAmount = BeanValidator.requirePositiveAmount(amount);
        if (!verifyPayment()) {
            throw new IllegalStateException("Card verification failed");
        }
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        return "Paid Rs." + validAmount + " via " + cardName + " (****" + last4 + ")";
    }

    @Override
    public String toString() {
        return "Card [cardName=" + cardName + ", cardNumber=" + cardNumber + "]";
    }
}
