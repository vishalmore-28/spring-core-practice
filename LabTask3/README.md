# LabTask3 — Spring Core Hybrid Constructor & Setter Injection

Demonstrates combining required XML `<constructor-arg>` injection with optional `<property>` setter injection across five domain beans (`BankCustomer`, `Doctor`, `Product`, `Student`, and `MovieBooking`).

## Package Structure
- `com.NIT.LabTask3` — `App` entry point managing `ConfigurableApplicationContext`
- `com.NIT.LabTask3.model` — Domain POJOs (`BankCustomer`, `Doctor`, `Product`, `Student`, `MovieBooking`)
- `com.NIT.LabTask3.validation` — `BeanValidator` constructor and setter guards
- `src/main/resources/com/NIT/LabTask3/ApplicationContext.xml` — Spring XML bean definitions
- `src/test/java/com/NIT/LabTask3/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML filename, location & setter typo**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml`, moved it to `src/main/resources`, and fixed `Student.setunivercityName` (`setUniversityName`) along with `studentId` (`String` -> `int`) and spelling typos (`Hyderabad`, `Eye Specialist`, `ABC Hospital`).
2. **Organized into clean packages**: Separated `model` POJOs and `validation` helpers from `App`.
3. **Activated all 5 beans & closed context**: Retrieved all 5 beans (`BankCustomer`, `Doctor`, `Product`, `Student`, `MovieBooking`) inside `try-with-resources`.
4. **Added getters, validation & JUnit 5 tests**: Configured `<parameters>true</parameters>`, `maven.compiler.release=17`, `BeanValidator` checks, and `junit-jupiter` `5.12.2` unit tests.

## Build, Test & Run
```bash
mvn test
```
