package com.NIT.Demo.model;

import com.NIT.Demo.exception.InsufficientBalanceException;
import com.NIT.Demo.exception.InvalidAmountException;

/**
 * Simple bank account supporting validated deposits and withdrawals.
 */
public class BankAccount {

    private int balance;

    public BankAccount() {
        this(0);
    }

    public BankAccount(int initialBalance) {
        if (initialBalance < 0) {
            throw new InvalidAmountException("Initial balance cannot be negative");
        }
        this.balance = initialBalance;
    }

    public int getBalance() {
        return balance;
    }

    public int deposit(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero");
        }
        balance += amount;
        return balance;
    }

    public int withdraw(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance: requested " + amount + ", available " + balance);
        }
        balance -= amount;
        return balance;
    }
}
