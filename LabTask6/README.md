# LabTask6 — Spring Core XML Collection Injection (`List`, `Vector`, `Set`, `LinkedHashSet`, `Map`)

Demonstrates Spring XML collection injection across five domain models (`SmartHome`, `Restaurant`, `RailwayCoach`, `GamingTournament`, `SpaceMission`) using `<list>`, `<set>`, and `<map>` elements mapped to `List`, `ArrayList`, `Vector`, `Set`, `LinkedHashSet`, and `Map`.

## Package Structure
- `com.NIT.LabTask6` — `App` entry point managing `ConfigurableApplicationContext`
- `com.NIT.LabTask6.model` — 5 parameterized domain POJOs (`SmartHome`, `Restaurant`, `RailwayCoach`, `GamingTournament`, `SpaceMission`)
- `com.NIT.LabTask6.validation` — `CollectionValidator` guards for non-empty collections/maps and non-blank entries
- `src/main/resources/com/NIT/LabTask6/ApplicationContext.xml` — Spring XML collection bean definitions
- `src/test/java/com/NIT/LabTask6/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed XML filename & classpath location**: Renamed `ApplicationContaxt.xml` to `ApplicationContext.xml` and moved it from `src/main/java` to `src/main/resources`.
2. **Fixed property naming & data typos**: Fixed `GamingTournament` XML property `Players` -> `players`, synchronized passenger `"Vaihav"` -> `"Vaibhav"`, trimmed whitespace in cuisines, and corrected spelling (`Maharashtrian`, `Gujarati`, `General`, `Good Staff`).
3. **Added generics, getters & clean packages**: Replaced raw `List`/`Vector`/`Set`/`Map` types with parameterized `<String>` collections, added getters, and organized models under `com.NIT.LabTask6.model`.
4. **Activated all 5 beans & closed context**: Removed stray `"Hello World!"` and loaded all five beans inside `try-with-resources` with `ConfigurableApplicationContext`.
5. **Added validation & JUnit 5 tests**: Upgraded `pom.xml` (Java 17, JUnit Jupiter 5.12.2) and added tests verifying all five beans and empty/blank collection guards.

## Build, Test & Run
```bash
mvn test
```
