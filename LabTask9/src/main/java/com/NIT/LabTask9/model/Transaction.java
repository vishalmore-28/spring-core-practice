package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class Transaction {

    private String transactionId;
    private String transactionType;
    private Double amount;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = BeanValidator.requireNonBlank(transactionId, "transactionId");
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = BeanValidator.requireNonBlank(transactionType, "transactionType");
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = BeanValidator.requireNonNegativeDouble(amount, "amount");
    }

    @Override
    public String toString() {
        return "Transaction [transactionId=" + transactionId + ", transactionType=" + transactionType
                + ", amount=" + amount + "]";
    }
}
