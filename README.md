# LHM Payment System – Pay for Treatment

Applied Software Engineering (CP6UA19O) – Assignment 2
Aadithya Sooraj – 33151070

This project implements the **Pay for Treatment** use case from my Assignment 1 design for the LH Medical (LHM) case study. A client gets an estimate for a treatment course, accepts it, and pays it either self-funded by card or through their insurer, with any amount the insurer does not cover paid by card.

## Project structure

```
LHMPayment/
├── src/lhmpayment/     Source code (21 classes from the A1 class diagram + LHMPayment main + OCL)
└── test/lhmpayment/    JUnit 4 tests (8 test classes, 58 tests)
```

Main parts of the code:

- **Treatment items:** `TreatmentItem` (abstract) with `Consultation`, `Operation`, `Medicine`, `Physiotherapy` and `ClinicalReport`
- **Bridge pattern:** `TreatmentItem` (abstraction) uses `CostCalculator` (implementor) with `SelfFundedCost` and `InsuredCost`
- **Payments:** `Payment` (abstract) with `CardPayment` and `InsurerPayment`, plus `InsuranceClaim`, `InsurancePolicy` and `Insurer`
- **Use case control:** `LHMPaymentSystem`, which implements `PaymentSystemInterface`
- **OCL:** `OCL.java` checks the business rules (invariants, pre and post conditions) at runtime

## How to run

1. Open the project in Apache NetBeans (Java with Ant).
2. Run `LHMPayment.java` to see the eight client scenarios (self-funded, full and part insurance approval, expired policy, rejected estimate, rejected claim, card retry, and external charge) with the OCL checks printed.
3. Right-click the project and choose **Test** to run all 58 JUnit tests.

The tests use JUnit 4.13.2 and Hamcrest 1.3 (added under Test Libraries).
