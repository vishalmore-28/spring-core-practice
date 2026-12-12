# LabTask14 — Spring Core `@Primary` vs `@Qualifier`

Demonstrates combining `@Primary` (default candidate when injecting an interface without a qualifier) and `@Qualifier` (explicit bean override) using constructor injection and component scanning across `IrrigationSystem` and `HospitalRoom` hierarchies.

## Package Structure
- `com.NIT.LabTask14` — `App` entry point exercising both `IrrigationController` and `RoomAllocationService`
- `com.NIT.LabTask14.service` — `IrrigationSystem` (`DripIrrigation` `@Primary`, `SprinklerIrrigation`, `RainWaterIrrigation`) and `HospitalRoom` (`GeneralWard` `@Primary`, `PrivateRoom`, `IcuRoom`)
- `com.NIT.LabTask14.controller` — `IrrigationController` and `RoomAllocationService` using constructor injection
- `src/main/resources/com/NIT/LabTask14/ApplicationContext.xml` — Component-scan configuration
- `src/test/java/com/NIT/LabTask14/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed broken `SprinklerIrrigation` bean & qualifier mismatch**: Added missing `@Component("sprinklerIrrigation")`, fixed copy-pasted `"RainWaterIrrigation"` output text to `"Sprinkler Irrigation"`, and fixed capitalized `@Qualifier("SprinklerIrrigation")` / `@Qualifier("RainWaterIrrigation")` references that failed Spring's camelCase bean lookup.
2. **Removed duplicate XML/component bean definitions**: Removed redundant `<bean>` entries in `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
3. **Upgraded to constructor injection & activated both services**: Switched field `@Autowired` to clean immutable constructor injection and invoked both `IrrigationController` and `RoomAllocationService` in `App`.
4. **Cleaned typos & upgraded to JUnit 5**: Fixed `"Genral Ward"` / `"private Room"` typos, organized `service` and `controller` packages, upgraded `pom.xml` (Java 17, JUnit 5.12.2), and verified `@Primary` and `@Qualifier` resolution.

## Build, Test & Run
```bash
mvn test
```
