package com.NIT.LabTask11.model;

import com.NIT.LabTask11.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class Account {

    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private double balance;
    private String branch;
    private String ifscCode;

    public String getAccountNumber() {
        return accountNumber;
    }

    @Value("${accountNumber}")
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = BeanValidator.requireNonBlank(accountNumber, "accountNumber");
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    @Value("${accountHolderName}")
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = BeanValidator.requireNonBlank(accountHolderName, "accountHolderName");
    }

    public String getAccountType() {
        return accountType;
    }

    @Value("${accountType}")
    public void setAccountType(String accountType) {
        this.accountType = BeanValidator.requireNonBlank(accountType, "accountType");
    }

    public double getBalance() {
        return balance;
    }

    @Value("${balance}")
    public void setBalance(double balance) {
        this.balance = BeanValidator.requireNonNegativeDouble(balance, "balance");
    }

    public String getBranch() {
        return branch;
    }

    @Value("${branch}")
    public void setBranch(String branch) {
        this.branch = BeanValidator.requireNonBlank(branch, "branch");
    }

    public String getIfscCode() {
        return ifscCode;
    }

    @Value("${ifscCode}")
    public void setIfscCode(String ifscCode) {
        this.ifscCode = BeanValidator.requireNonBlank(ifscCode, "ifscCode");
    }

    @Override
    public String toString() {
        return "Account [accountNumber=" + accountNumber + ", accountHolderName=" + accountHolderName
                + ", accountType=" + accountType + ", balance=" + balance
                + ", branch=" + branch + ", ifscCode=" + ifscCode + "]";
    }
}
