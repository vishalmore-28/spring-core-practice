# LabTask4 — Spring Core XML Autowiring (`byName` & `byType`)

Demonstrates Spring XML automatic bean wiring using `autowire="byName"` and `autowire="byType"` across five bean pairs (`Employee`/`Department`, `Order`/`Payment`, `Student`/`Course`, `Hospital`/`Doctor`, `Laptop`/`Processor`).

## Package Structure
- `com.NIT.LabTask4` — `App` entry point managing `ConfigurableApplicationContext`
- `com.NIT.LabTask4.model` — 10 domain & collaborator POJOs
- `com.NIT.LabTask4.validation` — `BeanValidator` guards for IDs, non-blank text, and non-null collaborators
- `src/main/resources/com/NIT/LabTask4/ApplicationContext.xml` — Spring XML autowiring definitions
- `src/test/java/com/NIT/LabTask4/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML filename & classpath location**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
2. **Organized into clean packages**: Moved all 10 domain models into `com.NIT.LabTask4.model` and validation helpers into `com.NIT.LabTask4.validation`.
3. **Activated all 5 autowired pairs & closed context**: Removed stray `"Hello World!"`, enabled all 5 beans inside `try-with-resources`, and fixed minor XML text typos (`Eye Specialist`, `ABC Hospital`).
4. **Added getters, collaborator validation & JUnit 5 tests**: Upgraded `pom.xml` (`maven.compiler.release=17`, `junit-jupiter` `5.12.2`, `maven-surefire-plugin` `3.5.3`) and added unit tests verifying every autowired reference and null/invalid input guard.

## Build, Test & Run
```bash
mvn test
```
