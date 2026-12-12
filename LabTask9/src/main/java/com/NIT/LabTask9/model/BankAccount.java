package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private Double balance;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = BeanValidator.requireNonBlank(accountNumber, "accountNumber");
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = BeanValidator.requireNonBlank(accountHolderName, "accountHolderName");
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = BeanValidator.requireNonNegativeDouble(balance, "balance");
    }

    @Override
    public String toString() {
        return "BankAccount [accountNumber=" + accountNumber + ", accountHolderName=" + accountHolderName
                + ", balance=" + balance + "]";
    }
}
