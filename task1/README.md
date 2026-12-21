# Task 1 - Cucumber BDD Shopping Cart

CSE482 Automated Software Testing lab, Part A.

## Stack

Java 17, Maven, Cucumber 7 (cucumber-java, cucumber-junit-platform-engine, cucumber-picocontainer), JUnit 5.

## Layout

```
pom.xml
src/main/java/shop/Cart.java                      the cart logic (system under test)
src/test/java/shop/runner/RunCucumberTest.java    @Suite runner
src/test/java/shop/steps/World.java               shared state, injected with picocontainer
src/test/java/shop/steps/Hooks.java               @Before / @After / @AfterStep
src/test/java/shop/steps/ParameterTypes.java      {money} and {code} custom types
src/test/java/shop/steps/CartSteps.java           step definitions
src/test/resources/features/cart.feature          basic + negative scenarios
src/test/resources/features/cart_advanced.feature Background, Scenario Outline, Data Table
src/test/resources/junit-platform.properties      glue, tags, reporting
target/cucumber-reports/                          HTML + JSON reports
screenshots/
```

## Cart rules

Pen $2, Notebook $5, Backpack $40, Headphones $60. Max 10 of any one item.
SAVE10 is 10% off anything. SAVE20 is 20% off but only once the subtotal is $100 or more.
Shipping is $5, free once the discounted subtotal reaches $50. An empty cart doesn't pay shipping.

## Running it

```bash
mvn test
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="@regression"
mvn test -Dcucumber.filter.tags="not @negative"
```

21 scenarios, all passing. Report is in target/cucumber-reports/cucumber.html.

## Screenshots

1. 1_undefined_steps.png - mvn test before any step was written, showing Cucumber's own snippets.
2. 2_all_scenarios_passing.png - everything passing.
3. 3_tag_run_smoke.png - a tag filtered run.

## A couple of notes

- Removing an item deletes the whole line instead of just lowering the quantity, matches the "must not appear after removal" requirement.
- SAVE20 below $100 still gets accepted as a code, it just gives $0 off, since the lab doesn't say it should be rejected outright.
- An empty cart pays $0 shipping. Charging $5 for a cart with nothing in it didn't make sense.
