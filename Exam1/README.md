# Exam1 — Spring Core Constructor, Setter & XML Autowiring (`byType` & `byName`)

Practical exam covering constructor injection (`Product`), setter injection (`Employee`), `autowire="byType"` (`Car` <- `Engine`), and `autowire="byName"` (`Mobile` <- `Battery`).

## Package Structure
- `com.NIT.Exam1` — `App` entry point exercising all 4 Spring XML beans
- `com.NIT.Exam1.model` — `Product`, `Employee`, `Engine`, `Car`, `Battery`, `Mobile`
- `com.NIT.Exam1.validation` — `BeanValidator` guards for non-blank strings, non-negative prices, and non-null collaborators
- `src/main/resources/com/NIT/Exam1/ApplicationContext.xml`
- `src/test/java/com/NIT/Exam1/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed Car/Engine dependency bug**: Replaced raw `Car.Engine` String property and inverted `Engine.engineType` Car reference with proper `Car -> Engine` `autowire="byType"` wiring.
2. **Moved XML config & normalized bean IDs**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` in `src/main/resources` and standardized camelCase bean IDs (`product`, `employee`, `car`, `engine`, `mobile`, `battery`).
3. **Activated all beans & closed context**: Displayed all 4 beans instead of only `Mobile`, removed `"Hello World!"`, and added getters, `BeanValidator` guards, and JUnit 5 tests.

## Build, Test & Run
```bash
mvn test
```
