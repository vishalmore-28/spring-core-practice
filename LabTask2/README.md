# LabTask2 — Spring Core XML Constructor Injection

Demonstrates Spring IoC container configuration using `ClassPathXmlApplicationContext` and XML `<constructor-arg>` dependency injection across five immutable domain beans (`Employee`, `Book`, `Car`, `BankAccount`, and `Mobile`).

## Package Structure
- `com.NIT.LabTask2` — `App` entry point managing `ConfigurableApplicationContext`
- `com.NIT.LabTask2.model` — Immutable domain classes (`Employee`, `Book`, `Car`, `BankAccount`, `Mobile`)
- `com.NIT.LabTask2.validation` — `BeanValidator` constructor argument guards
- `src/main/resources/com/NIT/LabTask2/ApplicationContext.xml` — Spring XML `<constructor-arg>` bean definitions
- `src/test/java/com/NIT/LabTask2/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML typo & Maven classpath packaging**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` and moved it from `src/main/java` into `src/main/resources`.
2. **Fixed `<constructor-arg>` parameter matching**: Aligned `brand` and `price` parameter names in `Mobile` and XML, and enabled `<parameters>true</parameters>` in `maven-compiler-plugin` so Spring resolves parameter names reliably.
3. **Refactored into domain packages & immutable models**: Replaced generic `Question1`–`Question5` classes with typed domain models (`Employee`, `Book`, `Car`, `BankAccount`, `Mobile`) in `com.NIT.LabTask2.model` and validation helpers in `com.NIT.LabTask2.validation`.
4. **Improved types, lifecycle & test coverage**: Converted `Car.price` from `String` to `double`, activated all 5 beans inside `try-with-resources`, fixed book title/author typos, and added JUnit 5 tests (`5.12.2`).

## Build, Test & Run
```bash
mvn test
```
