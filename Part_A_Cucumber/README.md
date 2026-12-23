# Shopping cart BDD | Part A

A Java shopping cart and Cucumber test suite for testing shopping cart behaviour.

## Requirements and setup

- Java 17 or later (JDK).
- Apache Maven 3.9 or later.
- Internet access on the first Maven run to download dependencies.

Open this directory (the one containing `pom.xml`) in VS Code or IntelliJ IDEA. In the terminal:

```sh
java -version
mvn -version
mvn test
```

The `RunCucumberTest` suite discovers the feature files through JUnit Platform. Cucumber 7 and JUnit 5 dependencies are declared in the POM.

## Task 1 — Gherkin and Cucumber basics

`cart.feature` covers adding items, increasing quantities, removing items, the empty cart, mixed subtotal, both shipping outcomes and three negative scenarios. Its initial version is in `evidence/task1-initial-cart.feature`. The initial run must show undefined steps because no Java step definitions exist at that point. The final implementation is in `src/main/java/shop/Cart.java`.

## Task 2 — Intermediate Cucumber

- Both features use a Background to create an empty cart.
- `pricing.feature` uses one Scenario Outline with eight example rows, including SAVE10, SAVE20 at $99 and $100, an invalid code, and the shipping boundary at $49 and $50. It also verifies that shipping uses the post-discount subtotal.
- `CartSteps` reads a DataTable using `asMaps()`.
- `CartAssertions` uses the custom money parameter in shipping, discounted subtotal and total steps.
- `CartHooks` prepares and clears state and attaches details after a failed step.
- PicoContainer injects the same scenario-specific `World` into the hooks, action steps and assertion steps.
- Negative scenarios check exact exception messages and verify that invalid operations leave item quantities unchanged.

## Run by tag

```sh
mvn test
mvn test "-Dcucumber.filter.tags=@smoke"
mvn test "-Dcucumber.filter.tags=@regression"
mvn test "-Dcucumber.filter.tags=@negative"
mvn test "-Dcucumber.filter.tags=not @negative"
```

The quotes also work in Windows PowerShell. Each run overwrites the generated reports under `target/`. After the complete suite, copy `target/cucumber-report.html` and `target/cucumber-report.json` into `reports/` to retain the complete report separately.

## Behaviour decisions

An empty cart has zero shipping and zero total. A removal removes the entire named item. An attempted addition above 10 throws `Maximum 10 units per item`. SAVE20 below $100 is rejected with `SAVE20 requires subtotal of at least $100`. Both messages are chosen because the assignment does not specify exact wording for those cases. A previously applied SAVE20 is effective only when the current subtotal still meets its minimum. Monetary arithmetic uses BigDecimal with two decimal places. In the outline, NONE represents proceeding without a discount and is never passed to the cart as a code.

## Repository submission

Create a single GitHub repository for the lab and place the contents of this folder at the repository root (or merge the other lab parts into separate directories in that repository as appropriate). Commit the source, POM, README, reports and genuine evidence. Do not commit the Maven `target/` build directory.

Review your instructor's independent-work requirement. This is an AI-assisted reference implementation. Do not represent generated work as independently authored or claim that a test was run without its actual evidence.

## Verification record

The supplied evidence was produced with Java 21, Cucumber 7.20.1 and JUnit Platform 1.11.4. The restricted environment did not have Maven installed initially. Maven was downloaded and a run was started with the initial feature before step definitions existed, but dependency resolution was too slow to complete and the installed runtime lacked the full JDK release metadata. The same JUnit suite was independently compiled and run using the JUnit Platform Console Launcher with the downloaded Cucumber dependencies. The Maven POM is supplied for a normal JDK installation, but a successful `mvn test` run has not been verified here.

| Run | Scenarios | Result |
|---|---:|---|
| Initial feature without step definitions | 7 | Undefined, as expected |
| Complete suite | 18 | 18 passed, 109 steps passed |
| @smoke | 4 | 4 passed |
| @regression | 14 | 14 passed |
| @negative | 5 | 5 passed |
| not @negative | 13 | 13 passed |

The complete HTML and JSON reports in `reports/` are genuine generated Cucumber output from the complete run. The text files in `evidence/` contain the actual console output. The PNGs are images rendered from those transcripts, not screenshots of a live Maven terminal. To obtain the submission screenshots, run Maven locally using the listed commands and capture the actual terminal window. To reproduce undefined snippets, create a separate copy of the project, keep only `RunCucumberTest.java` in the test Java folder, replace the two feature files with the contents of `evidence/task1-initial-cart.feature` saved as `cart.feature`, and run `mvn test`.

No GitHub repository was published from this environment because it has no authenticated GitHub account.
