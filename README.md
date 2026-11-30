# Lab 08 – Software Maintenance

## Description
Solution for **Lab Task 08** of **Software Construction** (5th Semester, Software Engineering,
UET Abbottabad Campus, Instructor: Engr. Rizwan Shah).

## Objective
Practice identifying code smells, refactoring legacy logic into maintainable patterns, and
implementing diagnostic observability features.

## Technologies Used
Java 17, Apache Maven, NetBeans IDE, JUnit 5

## Project Structure
```
MaintainabilityLab/
├── pom.xml
└── src/
    ├── main/java/com/uet/
    │   ├── billing/    DiscountPolicy, VipDiscount, OrderService, HolidayDiscount, Main   (lab manual example)
    │   ├── reports/    ReportFormatter, PdfFormatter, CsvFormatter, Notifier, EmailNotifier,
    │   │               ReportManager, Main
    │   │   └── legacy/ ReportManager, EmailClient   (the original code, kept for comparison)
    │   ├── banking/    BankTransfer (record), Main, StackTraceDemo
    │   └── tracing/    MdcSimulator, PaymentProcessor, Main
    └── test/java/com/uet/...   JUnit 5 tests for each package
```

## Tasks Completed
- **Lab manual example – OrderService:** a Strategy (`DiscountPolicy`) injected through the
  constructor; fail-fast checks; a new `HolidayDiscount` is added without changing `OrderService`.
- **Task 1 – Refactoring Legacy Code:** the four smells in `ReportManager` are fixed:
  (1) `String.join` instead of `+=` in a loop, (2) explicit null checks instead of an accidental
  `NullPointerException`, (3) a `ReportFormatter` interface (`PdfFormatter`, `CsvFormatter`)
  instead of hardcoded if/else, (4) a `Notifier` interface injected through the constructor
  instead of the static `EmailClient`.
  Behaviour changes on purpose: the trailing comma is gone, and an unknown or null report type
  now throws a clear `IllegalArgumentException` instead of doing nothing / crashing.
- **Task 2 – Fail-Fast and Immutable Boundaries:** `BankTransfer` is a Java record whose compact
  constructor uses `Objects.requireNonNull` and rejects an amount that is not strictly positive.
- **Task 3 – Structured Tracing:** `PaymentProcessor.charge(txId, amount)` mimics SLF4J MDC with
  `[TraceID: ...]` log lines and clears the context in a `finally` block (printing "Context Cleared").
- **Task 3 (second) – Automated Quality Gate:** JUnit 5 added to the `pom.xml`; the test
  `calculateTotal_appliesVipDiscount_withoutTouchingDatabase()` follows Arrange-Act-Assert.

## How to Run the Code
In NetBeans open a file and use right-click → **Run File**:
- `billing/Main.java`
- `reports/Main.java`
- `banking/Main.java`, and `banking/StackTraceDemo.java` (for the uncaught stack trace)
- `tracing/Main.java`

## How to Run the Tests
- NetBeans: right-click the project → **Test**
- Command line: `mvn test`

## Author
[Student Name] – [Registration Number]
