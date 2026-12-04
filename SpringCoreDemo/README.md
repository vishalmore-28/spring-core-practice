# SpringCoreDemo — Spring IoC Container & Bean Wiring

Introductory Spring Core project demonstrating XML bean configuration (`applicationContext.xml`) and `ClassPathXmlApplicationContext` container lifecycle management.

## Package Structure
- `com.pack1` — `Main` entry point with `try-with-resources` context management
- `com.pack1.model` — `Employee` POJO wired via setter injection
- `com.pack1.validation` — `BeanValidator` defensive input checks
- `src/main/resources/applicationContext.xml` — Spring XML bean definition
- `src/test/java/com/pack1/MainTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed method name typo (`diplay()` -> `display()`)** and added a clean `toString()` override on `Employee`.
2. **Closed Spring container properly**: Replaced unclosed `ApplicationContext` with `try (ConfigurableApplicationContext context = ...)` in `Main.java`.
3. **Organized into clean packages**: Separated `model` (`Employee`) and `validation` (`BeanValidator`) from the `Main` entry point.
4. **Upgraded dependencies & added tests**: Upgraded `spring-context` from `5.3.39` to `6.2.12`, set `maven.compiler.release=17`, added `BeanValidator` setter guards, and added JUnit Jupiter `5.12.2` unit tests.

## Build, Test & Run
```bash
mvn test
```
