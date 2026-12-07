package com.NIT.LabTask3.model;

import com.NIT.LabTask3.validation.BeanValidator;

/**
 * BankCustomer bean combining required constructor injection with optional setter injection.
 */
public class BankCustomer {

    private final int customerId;
    private final String customerName;
    private String accountType;
    private String branchName;

    public BankCustomer(int customerId, String customerName) {
        this.customerId = BeanValidator.requirePositive(customerId, "customerId");
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = BeanValidator.requireNonBlank(accountType, "accountType");
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = BeanValidator.requireNonBlank(branchName, "branchName");
    }

    @Override
    public String toString() {
        return "BankCustomer [customerId=" + customerId + ", customerName=" + customerName
                + ", accountType=" + accountType + ", branchName=" + branchName + "]";
    }
}
