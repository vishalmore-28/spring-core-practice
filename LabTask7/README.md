# LabTask7 — Spring Core XML Object Collection Injection (`<ref bean="..."/>`)

Demonstrates injecting collections of domain bean references (`List<Student>`, `Set<Employee>`, `List<Product>`, `Map<Integer, Doctor>`, and `Vector<Course>`) through Spring XML configuration.

## Package Structure
- `com.NIT.LabTask7` — `App` entry point managing `ConfigurableApplicationContext`
- `com.NIT.LabTask7.model` — Domain POJOs (`Student`, `Employee`, `Product`, `Doctor`, `Course`)
- `com.NIT.LabTask7.service` — Container beans (`College`, `Company`, `ShoppingCart`, `Hospital`, `TrainingInstitute`)
- `com.NIT.LabTask7.validation` — `BeanValidator` guards for positive IDs, non-blank strings, non-negative numbers, and non-empty collections/maps
- `src/main/resources/com/NIT/LabTask7/ApplicationContext.xml` — Spring XML bean & collection reference definitions
- `src/test/java/com/NIT/LabTask7/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML filename & classpath location**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
2. **Organized into clean layered packages**: Separated domain entities (`model`) from collection-holding containers (`service`) and shared validation (`validation`).
3. **Fixed naming, encapsulation & typos**: Made `ShoppingCart.products` private with getters, renamed `shoping` -> `shoppingCart` and `employee` -> `employees`, and fixed `"Devlopment"` -> `"Development"`.
4. **Activated all 5 container beans & closed context**: Un-commented Questions 1–4 and managed `ConfigurableApplicationContext` with `try-with-resources`.
5. **Added validation guards & JUnit 5 tests**: Upgraded `pom.xml` (Java 17, JUnit Jupiter 5.12.2) and verified object-collection wiring and invalid-input edge cases.

## Build, Test & Run
```bash
mvn test
```
