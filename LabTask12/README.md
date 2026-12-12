# LabTask12 — Spring Core `@Autowired` & `@Qualifier` Strategy Selection

Demonstrates resolving ambiguous dependencies with `@Autowired` and `@Qualifier` across five multi-implementation service hierarchies (`PaymentService`, `NotificationService`, `DeliveryService`, `ReportGenerator`, `FoodDeliveryService`).

## Package Structure
- `com.NIT.LabTask12` — `App` entry point running all 5 qualified managers
- `com.NIT.LabTask12.service` — 5 strategy interfaces and 14 public implementation classes (each in its own file)
- `com.NIT.LabTask12.manager` — 5 consumer beans (`OrderService`, `NotificationManager`, `DeliveryManager`, `ReportService`, `FoodOrderService`) using `@Autowired` + `@Qualifier`
- `com.NIT.LabTask12.validation` — `BeanValidator` null-collaborator guards
- `src/main/resources/com/NIT/LabTask12/ApplicationContext.xml` — Spring XML bean & `<context:annotation-config/>` configuration
- `src/test/java/com/NIT/LabTask12/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed malformed XML `class` attribute & moved config to resources**: Fixed a literal newline inside `FoodOrderService`'s `class="..."` attribute, renamed `Application-Context.xml` to `ApplicationContext.xml`, and moved it to `src/main/resources`.
2. **Split multi-class files into proper public classes**: Extracted package-private implementations (`BikeDelivery`, `TruckDelivery`, `DroneDelivery`, `SwiggyDelivery`, `ZomatoDelivery`, `RestaurantDelivery`, `PdfReportGenerator`, `ExcelReportGenerator`, `HtmlReportGenerator`) into standalone public `.java` files under `com.NIT.LabTask12.service`.
3. **Removed stray `@Component`, method-name collisions & typos**: Removed unused `@Component` on `CreditCardPayment`, renamed methods that collided with class names (`NotificationService()`, `DeliveryManager()`, `ReportGenerator()`, `FoodDeliveryService()`), and fixed `"Notifucation"` / `"Excal"` / `"Html"` typos.
4. **Activated all 5 managers & added JUnit 5 tests**: Returned verifiable values from each manager, wrapped `ConfigurableApplicationContext` in `try-with-resources`, upgraded `pom.xml` to Java 17 + JUnit 5.12.2, and verified all 5 qualified wirings and null guards.

## Build, Test & Run
```bash
mvn test
```
