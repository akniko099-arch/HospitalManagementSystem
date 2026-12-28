# Hospital Management System

Java console application for Assignment 2 demonstrating OOP principles: encapsulation, inheritance, abstraction (`Billable`), overriding, association, aggregation, and composition.

## Inheritance
- Direct superclass of `Patient` and `Doctor`: `Person`.
- Indirect superclass of `Patient` and `Doctor`: `Object` (`toString()` is overridden).

## How to Run
1. Open `HospitalManagementSystem` in IntelliJ IDEA.
2. Run `src/Main.java`.
3. Use console menu options `1`–`8` (`0` to exit).

## Test Scenarios

| Test scenario | Input | Expected result | Actual result |
|---|---|---|---|
| Create patient and doctor objects | Start `Main` | Unique IDs across both subclasses | Passed |
| Invalid name, age or salary | Blank / negative values | Safe defaults or unchanged state | Passed |
| Charge 2000 to balance 5000 | Option 6, ID `1`, `2000` | Balance becomes `7000.0` | Passed |
| Pay 3000 from balance 7000 | Option 7, ID `1`, `3000` | Balance becomes `4000.0` | Passed |
| Pay 5000 from balance 4000 | Option 7, ID `1`, `5000` | Rejected; balance unchanged | Passed |
| Zero, negative or nonfinite amount | `0`, `-50`, `NaN` | Rejected; balance unchanged | Passed |
| Update doctor specialization | Option 8, ID `4`, `"Dermatology"` | Appointment shows updated specialization | Passed |
| Display department / appointment | Options 3 and 4 | Correct linked objects and details | Passed |
| Unknown ID or invalid menu input | ID `999`, `"abc"` | Error message; menu continues | Passed |
| Select Exit | Option `0` | Application exits normally | Passed |