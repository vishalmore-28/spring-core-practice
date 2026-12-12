# Exam2 — Spring Core Hybrid DI, Object Collections & Prototype Scopes

Practical exam combining constructor injection (`Employee` <- `Manager`), setter list injection (`List<Project>`), `Set<String>` injection (`Course`), and `scope="prototype"` beans (`Order`, `Cab`).

## Package Structure
- `com.NIT.Exam2` — `App` entry point exercising all 4 domain beans
- `com.NIT.Exam2.model` — `Employee`, `Manager`, `Project`, `Course`, `Order`, `Cab`
- `com.NIT.Exam2.validation` — `BeanValidator` guards for IDs, non-blank strings, and non-empty collections
- `src/main/resources/com/NIT/Exam2/ApplicationContext.xml`
- `src/test/java/com/NIT/Exam2/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed constructor/type mismatch in `Employee` XML**: Replaced raw string `<constructor-arg value="arun"/>` and `<value>project 1</value>` with proper `<ref bean="manager"/>` and `<ref bean="project1"/>`/`<ref bean="project2"/>`, and matched a 4-arg constructor + `setProjects(List<Project>)`.
2. **Fixed `Cab` prototype instantiation crash**: Added a public no-arg constructor to `Cab` (previously only a 4-arg constructor existed, causing `BeanCreationException` on `getBean("cab")`).
3. **Removed empty `context.xml` & completed `Course`/`Order` wiring**: Moved `ApplicationContext.xml` to `src/main/resources`, wired `course` and `order`, and fixed `"Java Devloper"` -> `"Java Developer"`.
4. **Added getters, validation & JUnit 5 tests**: Organized `model`/`validation` packages, upgraded to Java 17 + JUnit 5.12.2, and verified object collections, prototype isolation, and edge-case guards.

## Build, Test & Run
```bash
mvn test
```
