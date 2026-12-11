# LabTask5 — Spring Core XML Autowiring (`byType` & `byName`)

Demonstrates Spring XML automatic bean wiring using `autowire="byType"` and `autowire="byName"` across five domain bean pairs (`Hospital`/`Doctor`, `Order`/`Payment`, `SchoolClass`/`Teacher`, `FoodOrder`/`DeliveryPartner`, `BankAccount`/`Customer`).

## Package Structure
- `com.NIT.LabTask5` — `App` entry point managing `ConfigurableApplicationContext`
- `com.NIT.LabTask5.model` — 10 domain & collaborator POJOs
- `com.NIT.LabTask5.validation` — `BeanValidator` guards for non-blank text and non-null collaborators
- `src/main/resources/com/NIT/LabTask5/ApplicationContext.xml` — Spring XML autowiring definitions
- `src/test/java/com/NIT/LabTask5/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML filename & classpath location**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
2. **Completed missing XML property & fixed typos**: Added missing `foodName` property on `FoodOrder` (which previously resolved to `null`) and fixed `"dr.sherma"` / `"abc Hospital"` text typos.
3. **Organized into clean packages**: Moved all 10 domain models into `com.NIT.LabTask5.model` and validation helpers into `com.NIT.LabTask5.validation`.
4. **Activated all 5 autowired pairs & closed context**: Removed stray `"Hello World!"`, enabled all 5 beans inside `try-with-resources` with `ConfigurableApplicationContext`.
5. **Added validation guards & JUnit 5 tests**: Upgraded `pom.xml` (`maven.compiler.release=17`, `junit-jupiter` `5.12.2`, `maven-surefire-plugin` `3.5.3`) and added unit tests verifying every autowired dependency and invalid-input guard.

## Build, Test & Run
```bash
mvn test
```
