package com.NIT.Demo;

import com.NIT.Demo.exception.InsufficientBalanceException;
import com.NIT.Demo.exception.InvalidAmountException;
import com.NIT.Demo.model.BankAccount;

/**
 * Demonstrates validated bank deposits, withdrawals, and custom domain exceptions.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("=== Core Java Demo: BankAccount & Custom Exceptions ===");
        BankAccount account = new BankAccount();

        System.out.println("Deposit 90 -> balance: " + account.deposit(90));
        System.out.println("Withdraw 40 -> balance: " + account.withdraw(40));

        try {
            account.withdraw(180);
        } catch (InsufficientBalanceException ex) {
            System.out.println("Caught InsufficientBalanceException -> " + ex.getMessage());
        }

        try {
            account.deposit(0);
        } catch (InvalidAmountException ex) {
            System.out.println("Caught InvalidAmountException -> " + ex.getMessage());
        }
    }
}
