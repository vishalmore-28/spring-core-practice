package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * BankAccount bean receiving a Customer collaborator via Spring XML byType autowiring.
 */
public class BankAccount {

    private String accountNumber;
    private String accountType;
    private Customer customer;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = BeanValidator.requireNonBlank(accountNumber, "accountNumber");
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = BeanValidator.requireNonBlank(accountType, "accountType");
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = BeanValidator.requireNonNull(customer, "customer");
    }

    @Override
    public String toString() {
        return "BankAccount [accountNumber=" + accountNumber + ", accountType=" + accountType + ", customer=" + customer
                + "]";
    }
}
