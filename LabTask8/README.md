# LabTask8 — Spring Core Prototype Bean Scope

Demonstrates Spring's `prototype` bean scope (`scope="prototype"`) across `FoodOrder`, `MovieTicket`, and `ProductOrder`, verifying that each `getBean()` call produces an independent object instance.

## Package Structure
- `com.NIT.LabTask8` — `App` entry point managing `ConfigurableApplicationContext`
- `com.NIT.LabTask8.model` — Prototype-scoped POJOs (`FoodOrder`, `MovieTicket`, `ProductOrder`)
- `com.NIT.LabTask8.validation` — `BeanValidator` guards for positive IDs/amounts and non-blank text
- `src/main/resources/com/NIT/LabTask8/ApplicationContext.xml` — Spring XML prototype bean definitions
- `src/test/java/com/NIT/LabTask8/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML filename & classpath location**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
2. **Removed unused import & unified container**: Removed stray `java.net.MulticastSocket` import, un-commented Questions 1–2, and closed `ConfigurableApplicationContext` cleanly via `try-with-resources`.
3. **Organized into clean packages**: Moved domain models into `com.NIT.LabTask8.model` and added `BeanValidator` under `com.NIT.LabTask8.validation`.
4. **Added validation & JUnit 5 tests**: Upgraded `pom.xml` (Java 17, JUnit Jupiter 5.12.2) and added tests verifying distinct prototype instances (`assertNotSame`) and invalid-input guards.

## Build, Test & Run
```bash
mvn test
```
