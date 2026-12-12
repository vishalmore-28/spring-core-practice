# Exam3 — Spring Core Component Scan, `@Qualifier` & Runner Orchestration

Practical exam demonstrating `<context:component-scan>`, constructor `@Qualifier` injection (`OrderProcessor` -> `UPI`), multiple `@Service` implementations (`CreditCard`, `DebitCard`, `UPI`, `CashOnDelivery`), and a `CommandLineRunner` (`FoodDeliveryRunner`) configured via `Application.properties`.

## Package Structure
- `com.NIT.Exam3` — `App` entry point exercising `OrderProcessor` and `FoodDeliveryRunner`
- `com.NIT.Exam3.service` — `PaymentService` implementations (`CreditCard`, `DebitCard`, `UPI`, `CashOnDelivery`)
- `com.NIT.Exam3.processor` — `OrderProcessor` using constructor `@Qualifier("upi")`
- `com.NIT.Exam3.runner` — `CommandLineRunner` & `FoodDeliveryRunner`
- `com.NIT.Exam3.validation` — `BeanValidator` guards
- `src/main/resources/com/NIT/Exam3/` — `ApplicationContext.xml` and `Application.properties`
- `src/test/java/com/NIT/Exam3/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML namespace & missing component-scan**: Added `xmlns:context`, `<context:component-scan base-package="com.NIT.Exam3"/>`, and `<context:property-placeholder>` in `ApplicationContext.xml` (moved to `src/main/resources`).
2. **Fixed `@Qualifier("upiPayment")` mismatch & duplicate constructor**: Aligned `@Qualifier("upi")` with `@Service("upi")` and removed the ambiguous un-annotated no-arg constructor that bypassed injection.
3. **Completed `UPI`/`CashOnDelivery` stubs & removed duplicate annotations**: Implemented `processPayment(double)` across all four payment services and removed redundant `@Component` alongside `@Service`.
4. **Activated `FoodDeliveryRunner` & fixed `.properties` typos**: Fixed `stetus=ProsessingS` -> `order.status=Processing`, bound `order.amount` and `order.status` in `FoodDeliveryRunner`, and added JUnit 5 tests.

## Build, Test & Run
```bash
mvn test
```
