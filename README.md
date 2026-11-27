# Lab Task 09 – Software Maintenance

**University of Engineering and Technology, Abbottabad Campus**

**Subject:** Software Construction  
**Semester:** 5th Semester – Software Engineering  
**Instructor:** Engr. Rizwan Shah  
**Session:** Fall 2026

## Project Overview

This project demonstrates software maintenance practices through legacy code refactoring, defensive programming, structured tracing, and automated unit testing using Java and Maven.

## Task 1 – Refactoring Legacy Code

Implemented:
- Efficient String joining using `String.join()`.
- Removed NullPointerException risk from type comparisons.
- Extracted `ReportFormatter` interface.
- Implemented `PdfReportFormatter` and `CsvReportFormatter`.
- Introduced `Notifier` interface.
- Implemented constructor dependency injection in `ReportManager`.

## Task 2 – Fail-Fast and Immutable Boundaries

Implemented an immutable Java Record named `BankTransfer`.

Features:
- `fromAccount`, `toAccount`, and `amount`.
- Null validation using `Objects.requireNonNull()`.
- Positive amount validation using `BigDecimal`.
- Tested negative amount and null account exceptions.

## Task 3 – Structured Tracing

Implemented `PaymentProcessor` with:
- Transaction ID tracking.
- TraceID console logging.
- Try-finally structure.
- Context cleanup demonstration.

Note: This task uses console simulation of SLF4J MDC as specified in the lab instructions.

## Task 4 – Automated Quality Gate (JUnit 5)

Implemented:
- JUnit Jupiter 5.11.4.
- Maven Surefire Plugin.
- `VipDiscount` implementation.
- `OrderService` with constructor injection.
- Isolated unit test using Arrange-Act-Assert.

**Test Method:** `calculateTotal_appliesVipDiscount_withoutTouchingDatabase()`

**Test Result:** 1 test passed, 0 failures, 0 errors.

## Technologies Used

- Java
- Apache Maven
- NetBeans IDE
- JUnit 5
- Git and GitHub

## How to Run

1. Clone or download this repository.
2. Open the project in NetBeans or another Maven-compatible IDE.
3. Reload Maven dependencies.
4. Run the required demonstration classes.
5. Execute unit tests using:

```bash
mvn clean test
```

## Project Objectives

The main objective is to improve code maintainability, enforce defensive programming, demonstrate diagnostic tracing, and establish automated software quality testing.

---

**Submitted by:** Software Engineering – 5th Semester  
**University of Engineering and Technology, Abbottabad Campus**
