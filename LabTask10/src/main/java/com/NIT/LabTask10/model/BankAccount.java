package com.NIT.LabTask10.model;

import com.NIT.LabTask10.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Value;

public class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private String bankName;
    private double minimumBalance;

    public String getAccountNumber() {
        return accountNumber;
    }

    @Value("${bank.accountNumber}")
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = BeanValidator.requireNonBlank(accountNumber, "accountNumber");
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    @Value("${bank.accountHolderName}")
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = BeanValidator.requireNonBlank(accountHolderName, "accountHolderName");
    }

    public String getAccountType() {
        return accountType;
    }

    @Value("${bank.accountType}")
    public void setAccountType(String accountType) {
        this.accountType = BeanValidator.requireNonBlank(accountType, "accountType");
    }

    public String getBankName() {
        return bankName;
    }

    @Value("${bank.bankName}")
    public void setBankName(String bankName) {
        this.bankName = BeanValidator.requireNonBlank(bankName, "bankName");
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    @Value("${bank.minimumBalance}")
    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = BeanValidator.requireNonNegativeDouble(minimumBalance, "minimumBalance");
    }

    @Override
    public String toString() {
        return "BankAccount [accountNumber=" + accountNumber + ", accountHolderName=" + accountHolderName
                + ", accountType=" + accountType + ", bankName=" + bankName
                + ", minimumBalance=" + minimumBalance + "]";
    }
}
