# LabTask9 — Spring Core Singleton vs Prototype Bean Scopes

Compares `scope="singleton"` and `scope="prototype"` across five domain bean pairs (`BankAccount`/`Transaction`, `ShoppingCart`/`ProductOrder`, `Hospital`/`Appointment`, `Restaurant`/`FoodOrder`, `Company`/`EmployeeProject`).

## Package Structure
- `com.NIT.LabTask9` — `App` entry point comparing instance identity across all 5 pairs
- `com.NIT.LabTask9.model` — 10 domain POJOs (`BankAccount`, `Transaction`, `ShoppingCart`, `ProductOrder`, `Hospital`, `Appointment`, `Restaurant`, `FoodOrder`, `Company`, `EmployeeProject`)
- `com.NIT.LabTask9.validation` — `BeanValidator` guards for non-blank strings, positive quantities, and non-negative amounts
- `src/main/resources/com/NIT/LabTask9/ApplicationContext.xml` — Spring XML singleton/prototype bean configurations
- `src/test/java/com/NIT/LabTask9/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML filename & classpath location**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
2. **Fixed invalid escape & activated all 5 pairs**: Fixed `"\ProductOrder"` escape bug in commented code, enabled all 5 singleton/prototype pairs via a shared `printScopePair` helper, and closed `ConfigurableApplicationContext` cleanly.
3. **Cleaned XML data typos**: Corrected `"Hydrabad"` -> `"Hyderabad"`, `"Prystym Care"` -> `"Pristyn Care"`, `"dr.Sherma"` -> `"Dr. Sharma"`, `"Taja Kitchen"` -> `"Taza Kitchen"`, and `"ai app"` -> `"AI App"`.
4. **Organized into clean packages & added validation**: Moved all 10 models to `com.NIT.LabTask9.model` with `BeanValidator` guards and added JUnit 5 tests verifying `assertSame` vs `assertNotSame` across all 10 beans.

## Build, Test & Run
```bash
mvn test
```
