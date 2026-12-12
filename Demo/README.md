# Demo — Core Java BankAccount & Custom RuntimeException Handling

Demonstrates clean domain exception handling (`InvalidAmountException`, `InsufficientBalanceException`) for validated bank account deposits and withdrawals.

## Package Structure
- `com.NIT.Demo` — `App` entry point exercising deposits, valid withdrawals, and caught exception flows
- `com.NIT.Demo.model` — `BankAccount` encapsulating balance invariants
- `com.NIT.Demo.exception` — `InvalidAmountException` and `InsufficientBalanceException`
- `src/test/java/com/NIT/Demo/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed exact-balance withdrawal bug (`>=` -> `>`)**: Previously `withdrow(90)` on a balance of `90` threw `InsufficientBalanceException`; updated to allow full-balance withdrawals and added a check for non-positive withdrawal amounts.
2. **Fixed naming, unused field & checked-exception clutter**: Renamed `withdrow` -> `withdraw`, removed unused `amount` field, and removed redundant `throws Exception` signatures from runtime exceptions.
3. **Separated bundled classes into packages**: Extracted `BankAccount`, `InvalidAmountException`, and `InsufficientBalanceException` from `App.java` into `model` and `exception` packages.
4. **Upgraded to Java 17 & JUnit 5**: Added tests verifying full-balance withdrawal, overdraft rejection, and zero/negative amount validation.

## Build, Test & Run
```bash
mvn test
```
