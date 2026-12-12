# ClassTask — Spring Core Java `@Configuration`, `@PropertySources` & `Environment`

Demonstrates pure Java configuration (`AnnotationConfigApplicationContext`, `@Configuration`, `@PropertySources`, and `Environment`) wiring multiple verified `IPayment` strategies (`Paytm`, `PhonePay`, `GPay`, and `ICICI`/`SBI` `Card` beans).

## Package Structure
- `com.NIT.ClassTask` — `App` entry point using `AnnotationConfigApplicationContext`
- `com.NIT.ClassTask.config` — `ShoppingConfiguration` loading 3 `.properties` files
- `com.NIT.ClassTask.service` — `IPayment` strategies (`Paytm`, `PhonePay`, `GPay`, `Card`) and `ShoppingPayment`
- `com.NIT.ClassTask.validation` — `BeanValidator` guards for digits, non-blank strings, and positive amounts
- `src/main/resources/com/NIT/ClassTask/*.properties`
- `src/test/java/com/NIT/ClassTask/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed incomplete stubs & empty `App`**: Implemented `verifyPayment()` and `processPayment(double)` across all providers (previously returning `null`), implemented `ShoppingPayment.checkout(double)`, and replaced `"Hello World!"` with full `AnnotationConfigApplicationContext` execution.
2. **Resolved `.properties` key collisions & missing values**: Added missing `merchantName` in `OnlinePaymentApp.properties`, prefixed `icici.*` and `sbi.*` keys in `ICICI.properties`/`SBI.properties` so both cards load without overwriting each other, and moved all `.properties` files to `src/main/resources`.
3. **Fixed naming & layered packages**: Renamed `ShopingConfigration` -> `ShoppingConfiguration` and `ShopingPayment` -> `ShoppingPayment`, organized `config`, `service`, and `validation` packages, and upgraded to Java 17 + JUnit 5.

## Build, Test & Run
```bash
mvn test
```
