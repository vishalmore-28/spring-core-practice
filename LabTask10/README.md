# LabTask10 — Spring Core `@PropertySource` & `@Value` External Configuration

Demonstrates externalizing configuration into `.properties` files (`bank.properties`, `course.properties`, `doctor.properties`, `employee.properties`, `mobile.properties`) and injecting values with `@Configuration`, `@PropertySource`, `PropertySourcesPlaceholderConfigurer`, and `@Value`.

## Package Structure
- `com.NIT.LabTask10` — `App` entry point loading all 5 property-configured beans
- `com.NIT.LabTask10.config` — `AppConfig` registering `@PropertySource` files and `PropertySourcesPlaceholderConfigurer`
- `com.NIT.LabTask10.model` — Domain POJOs (`Employee`, `MobilePhone`, `BankAccount`, `Course`, `Doctor`) with `@Value` setter injection
- `com.NIT.LabTask10.validation` — `BeanValidator` guards for positive IDs, non-blank strings, and non-negative numeric values
- `src/main/resources/com/NIT/LabTask10/ApplicationContext.xml` & `src/main/resources/*.properties`
- `src/test/java/com/NIT/LabTask10/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Moved XML config to resources**: Renamed `Application-Context.xml` to `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
2. **Organized into clean packages**: Separated `AppConfig` (`config`), domain models (`model`), and `BeanValidator` (`validation`).
3. **Strong typing, getters & setter validation**: Upgraded numeric fields (`price`, `minimumBalance`, `fees`, `consultationFee`, `courseId`, `doctorId`) from raw `String` to `int`/`double` with `@Value` setter injection and `BeanValidator` guards.
4. **Fixed typos & whitespace in properties**: Fixed `Dr.Sherma` -> `Dr. Sharma`, `Dermatologidt` -> `Dermatologist`, `saving` -> `Savings`, trimmed trailing spaces in `course.properties`, and standardized bean ID `Course` -> `course`.
5. **Activated all 5 beans & added JUnit 5 tests**: Enabled Questions 1–4 inside `try-with-resources` and added unit tests verifying property binding and validation guards.

## Build, Test & Run
```bash
mvn test
```
