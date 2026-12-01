package com.NIT.LabTask1.model;

import com.NIT.LabTask1.validation.BeanValidator;

/**
 * Bank account domain bean configured via Spring XML setter injection.
 */
public class Bank {

    private long accountNumber;
    private String customerName;
    private Double balance;

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = BeanValidator.requirePositive(accountNumber, "accountNumber");
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        if (balance == null) {
            throw new IllegalArgumentException("balance must not be null");
        }
        this.balance = BeanValidator.requireNonNegative(balance, "balance");
    }

    @Override
    public String toString() {
        return "Bank [accountNumber=" + accountNumber + ", customerName=" + customerName + ", balance=" + balance + "]";
    }
}
