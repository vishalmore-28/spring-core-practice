# LabTask11 — Spring Core XML `<context:property-placeholder>` & `@Value`

Demonstrates loading multiple `.properties` files (`emp.properties`, `Product.properties`, `account.properties`) via `<context:property-placeholder>` and binding typed fields with `@Value`.

## Package Structure
- `com.NIT.LabTask11` — `App` entry point loading `Employee`, `Product`, and `Account`
- `com.NIT.LabTask11.model` — Domain POJOs (`Employee`, `Product`, `Account`) with `@Value` setter injection
- `com.NIT.LabTask11.validation` — `BeanValidator` guards for positive IDs, non-negative stock/price/balance, and non-blank text
- `src/main/resources/com/NIT/LabTask11/ApplicationContext.xml` & `src/main/resources/*.properties`
- `src/test/java/com/NIT/LabTask11/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed `.properties` data bugs**: Removed stray trailing semicolon from `emp.city=hyd;` (`Hyderabad`), trimmed `emp.department=it ` (`IT`), and standardized casing in `Product.properties` and `account.properties`.
2. **Fixed typo in field name & moved XML to resources**: Renamed `Account.longaccountHolderName` to `accountHolderName`, renamed `Application-context.xml` to `ApplicationContext.xml`, and moved it to `src/main/resources`.
3. **Strong typing & clean packages**: Converted `productId`, `stock`, `price`, and `balance` from `String` to `int`/`double`, moved models into `com.NIT.LabTask11.model`, and added `BeanValidator` guards.
4. **Activated all 3 beans & added JUnit 5 tests**: Enabled `employee` and `product` beans inside `try-with-resources`, upgraded `pom.xml` to Java 17 + JUnit 5.12.2, and verified property injection and edge-case validation.

## Build, Test & Run
```bash
mvn test
```
