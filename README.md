# saas-core-lib

A lightweight, zero-dependency Java 17 utility library built for multi-branch SaaS, Point-of-Sale (POS), and inventory-driven web applications. Designed to be shared across Jakarta EE and Spring Boot web modules via Maven.

## Included Utilities

* **`io.github.ruecosta.saas.core.finance.TaxCalculator`**: Extracts tax-exclusive subtotals and tax amounts from tax-inclusive totals or unit prices (supports configurable tax rates such as 15% VAT).
* **`io.github.ruecosta.saas.core.util.CodeGenerator`**: Generates sequential, zero-padded business identifiers (e.g., `SUP-0001`, `BR-0012`) from existing codes.
* **`io.github.ruecosta.saas.core.audit.VarianceEvaluator`**: Compares opening stock, additions, deductions, and physical closing counts against absolute and percentage tolerances to flag critical variances.
* **`io.github.ruecosta.saas.core.security.PasswordPolicyValidator`**: Validates password strength (minimum 8 characters, uppercase letter, digit, and special character) and confirmation matching.

## Requirements

* Java 17+
* Apache Maven 3.8+

## Installation

Clone the repository and install the artifact into your local Maven repository (`~/.m2`):

git clone [https://github.com/RueCostaUI/saas-core-lib.git](https://github.com/RueCostaUI/saas-core-lib.git)
cd saas-core-lib
mvn clean install

Add the dependency to your project's pom.xml:
XML

<dependency>
    <groupId>io.github.ruecosta</groupId>
    <artifactId>saas-core-lib</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>

## Running Tests

The library includes a JUnit 5 test suite under `src/test/java` covering core financial, auditing, code-generation, and security edge cases:

* **`TaxCalculatorTest`**: Verifies tax-inclusive subtotal/tax extraction, unit-price calculations, zero-tax handling, `HALF_UP` rounding precision, and validation against null or negative inputs[cite: 6].
* **`CodeGeneratorTest`**: Verifies sequential incrementation, zero-padding width enforcement, case normalization, filtering of unrelated/malformed entries, and blank-prefix fallbacks[cite: 8].
* **`VarianceEvaluatorTest`**: Verifies book-closing stock calculations, variance ratio precision, critical flagging when exceeding absolute or percentage thresholds, and null-safe zero-throughput handling[cite: 5].
* **`PasswordPolicyValidatorTest`**: Verifies password complexity enforcement (minimum 8 characters, uppercase letter, digit, and special character), rejection of null/blank inputs, and confirmation matching[cite: 7].

Execute the full test suite with Maven:

```
mvn test
```

## Project Structure

```text
saas-core-lib/
├── LICENSE
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── io/
    │           └── github/
    │               └── ruecosta/
    │                   └── saas/
    │                       └── core/
    │                           ├── audit/
    │                           │   └── VarianceEvaluator.java
    │                           ├── finance/
    │                           │   └── TaxCalculator.java
    │                           ├── security/
    │                           │   └── PasswordPolicyValidator.java
    │                           └── util/
    │                               └── CodeGenerator.java
    └── test/
        └── java/
            └── io/
                └── github/
                    └── ruecosta/
                        └── saas/
                            └── core/
                                ├── audit/
                                │   └── VarianceEvaluatorTest.java
                                ├── finance/
                                │   └── TaxCalculatorTest.java
                                ├── security/
                                │   └── PasswordPolicyValidatorTest.java
                                └── util/
                                    └── CodeGeneratorTest.java
```
Usage Examples

1. TaxCalculator.TaxBreakdown breakdown = TaxCalculator.extractFromInclusive(
        new BigDecimal("1150.00"),
        new BigDecimal("0.15")
);
// breakdown.subTotal() -> 1000.00
// breakdown.taxAmount() -> 150.00
// breakdown.totalAmount() -> 1150.00

2. Sequential Code Generation (CodeGenerator)

String nextCode = CodeGenerator.nextSequentialCode(
        "SUP", 4, List.of("SUP-0001", "SUP-0002", "SUP-0009")
);
// nextCode -> "SUP-0010"

3. Stock Variance Evaluation (VarianceEvaluator)

VarianceEvaluator.VarianceResult result = VarianceEvaluator.evaluate(
        new BigDecimal("5000.00"), // opening stock
        new BigDecimal("2000.00"), // additions
        new BigDecimal("1500.00"), // deductions
        new BigDecimal("5150.00"), // physical closing
        new BigDecimal("300.00"),  // max absolute tolerance
        new BigDecimal("0.0010")   // max ratio tolerance (0.10%)
);
// result.bookClosing() -> 5500.00, result.varianceAmount() -> -350.00, result.critical() -> true

4. Password Validation (PasswordPolicyValidator)

boolean valid = PasswordPolicyValidator.isValid("Secure@2026"); // true
boolean same  = PasswordPolicyValidator.matches("Secure@2026", "Secure@2026"); // true

Companion Project

For a full multi-tenant Thymeleaf + Bootstrap 5 web UI wired to use this library, see starter-kit under RueCostaUI.

License

MIT License


<ElicitationsGroup message="Once you save the file in nano:">
  <Elicitation label="Commit and push README" query="Give me the git commands to commit and push this README.md to GitHub."/>
  <Elicitation label="README for starter-kit" query="Give me a single copy-paste README.md for the starter-kit project next."/>
  <Elicitation label="Push starter-kit repo" query="Walk me through creating and pushing the starter-kit GitHub repo from the terminal."/>
</ElicitationsGroup>


