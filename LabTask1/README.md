# LabTask1 — Spring Core XML Setter Injection

Demonstrates Spring IoC container configuration using `ClassPathXmlApplicationContext` and XML `<property>` setter injection across five domain POJOs (`Employee`, `Student`, `Product`, `Bank`, and `Mobile`).

## Package Structure
- `com.NIT.LabTask1` — `App` entry point loading the Spring IoC container
- `com.NIT.LabTask1.model` — Domain POJOs (`Employee`, `Student`, `Product`, `Bank`, `Mobile`)
- `com.NIT.LabTask1.validation` — `BeanValidator` defensive input checks
- `src/main/resources/com/NIT/LabTask1/ApplicationContext.xml` — Spring XML bean definitions
- `src/test/java/com/NIT/LabTask1/AppTest.java` — JUnit 5 verification tests

## Concepts Covered
- Spring IoC container (`ClassPathXmlApplicationContext`) with `try-with-resources` lifecycle management
- XML-based bean definitions and setter dependency injection (`<property name="..." value="..."/>`)
- Automatic type conversion from XML string values (`int`, `long`, `double`, `Double`, `String`)
- Defensive setter validation for IDs, non-blank strings, and non-negative monetary values
- JUnit 5 verification of container wiring and edge-case validation

## Bugs Fixed & Enhancements
1. **Removed stray notes causing 14 compile errors**: Cleaned up pasted reference text appended after `App.java` that broke compilation.
2. **Moved `ApplicationContext.xml` to `src/main/resources`**: Fixed Maven `FileNotFoundException` at runtime because XML configs under `src/main/java` are not packaged by default.
3. **Organized into dedicated packages**: Separated `model` POJOs, `validation` helpers, and the `App` entry point by responsibility.
4. **Aligned Spring & JUnit dependencies**: Unified `spring-context` and `spring-core` to `6.2.12` (replacing mixed `7.0.0-RC3` / `6.2.12`), set `maven.compiler.release=17`, and upgraded tests to JUnit Jupiter `5.12.2`.
5. **Activated all 5 bean tasks & closed context**: Replaced commented-out snippets and unclosed context calls with a single `try-with-resources` `ConfigurableApplicationContext` loading `task1`–`task5`.
6. **Improved domain typing & validation**: Updated `Product.productId` (`int`) and `Product.price` (`double`) from `String` and added `BeanValidator` checks across all domain setters.

## Build, Test & Run
```bash
mvn test
```
