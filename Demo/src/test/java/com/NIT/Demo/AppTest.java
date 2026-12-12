package com.NIT.Demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.Demo.exception.InsufficientBalanceException;
import com.NIT.Demo.exception.InvalidAmountException;
import com.NIT.Demo.model.BankAccount;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 tests for BankAccount operations and custom exception edge cases.
 */
class AppTest {

    @Test
    void depositsAndWithdrawsIncludingFullBalanceCleanly() {
        BankAccount account = new BankAccount();
        assertEquals(90, account.deposit(90));
        assertEquals(40, account.withdraw(50));
        assertEquals(0, account.withdraw(40));
    }

    @Test
    void throwsCustomExceptionsOnInvalidAmountsAndOverdrafts() {
        BankAccount account = new BankAccount(100);
        assertThrows(InvalidAmountException.class, () -> account.deposit(0));
        assertThrows(InvalidAmountException.class, () -> account.withdraw(-10));
        assertThrows(InsufficientBalanceException.class, () -> account.withdraw(180));
    }
}
