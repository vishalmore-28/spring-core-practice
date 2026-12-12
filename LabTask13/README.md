# LabTask13 — Spring Core Component Scan (`@Service`, `@Component`, `@Autowired`, `@Qualifier`)

Demonstrates stereotype scanning (`<context:component-scan>`) with `@Service` and `@Component` strategy beans resolved via `@Autowired` and `@Qualifier` across five workflows (`FoodOrder`, `PatientRecord`, `OnlineCourse`, `SmartHomeController`, `RailwayReservation`).

## Package Structure
- `com.NIT.LabTask13` — `App` entry point executing all 5 workflows
- `com.NIT.LabTask13.service` — 5 strategy interfaces and 10 public `@Service`/`@Component` implementations
- `com.NIT.LabTask13.manager` — 5 consumer beans (`FoodOrder`, `PatientRecord`, `OnlineCourse`, `SmartHomeController`, `RailwayReservation`)
- `com.NIT.LabTask13.validation` — `BeanValidator` guards for null dependencies, blank strings, and positive train numbers
- `src/main/resources/com/NIT/LabTask13/ApplicationContext.xml`
- `src/test/java/com/NIT/LabTask13/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Moved XML config & fixed naming typos**: Renamed `Application-Contaxt.xml` -> `ApplicationContext.xml` in `src/main/resources`, fixed `paitentRecord` -> `patientRecord`, and corrected `"paitent"` / `"Prosessing"` output typos.
2. **Split bundled classes into public files**: Extracted 10 package-private `@Service`/`@Component` implementations into standalone public `.java` files under `com.NIT.LabTask13.service`.
3. **Separated layers & closed context**: Moved consumers into `com.NIT.LabTask13.manager`, removed stray `"Hello World!"`, and wrapped `ConfigurableApplicationContext` in `try-with-resources`.
4. **Added validation & JUnit 5 tests**: Upgraded `pom.xml` (Java 17, JUnit Jupiter 5.12.2) and verified all 5 qualified wirings plus null-collaborator and invalid-input guards.

## Build, Test & Run
```bash
mvn test
```
