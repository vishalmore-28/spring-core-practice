package com.NIT.LabTask2.model;

import com.NIT.LabTask2.validation.BeanValidator;

/**
 * Immutable BankAccount bean populated via Spring XML constructor injection.
 */
public class BankAccount {

    private final long accountNumber;
    private final String customerName;
    private final Double balance;

    public BankAccount(long accountNumber, String customerName, Double balance) {
        this.accountNumber = BeanValidator.requirePositive(accountNumber, "accountNumber");
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
        this.balance = BeanValidator.requireNonNegative(balance, "balance");
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "BankAccount [accountNumber=" + accountNumber + ", customerName=" + customerName + ", balance=" + balance + "]";
    }
}
