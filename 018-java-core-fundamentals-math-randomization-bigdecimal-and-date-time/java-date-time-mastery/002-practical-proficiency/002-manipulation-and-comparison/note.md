# 002 — Manipulation and comparison

## Learning objective

Immutable plus/minus/with operations, comparisons, sorting and calendar validation.

## Arithmetic concepts covered

- Temporal extends TemporalAccessor: reading versus manipulation and measurement.
- Standard java.time classes are immutable; retain the result of arithmetic.
- TemporalUnit and ChronoUnit: units are distinct from fields; check support before using a unit.
- plus() and minus() operate using the supplied unit. Adding a negative amount reverses the direction.
- Instant handles DAYS as exactly 86,400 seconds, but does not support MONTHS.
- Calendar arithmetic adjusts invalid target days to valid days (e.g., January 31 + one month).
- Adding two months once can differ from adding one month twice.
- until() and ChronoUnit.between() measure complete signed units.
- LocalTime lacks the date context necessary to infer that an earlier clock time belongs to tomorrow.

## Status

Arithmetic theory and oral examination completed. [Temporal Calculator](exercises.md) is the next practical assignment. with(), comparisons and sorting will follow the arithmetic review.

## Notes and examples

Add your own explanations and code experiments here as we study.

[Back to curriculum](../../README.md)


### 3. Final revision questions
1. Why does Instant support DAYS but not MONTHS?
   because days can be converted to seconds
2. Why does adding one month to January 31 produce February 28, while MONTHS.between() returns zero?
   because the first is a chrono field, while the other is chrono unit, and depend on constant month of 30 days
3. Why does measuring the hours between 23:30 and 01:30 using LocalTime return −22 instead of 2?
   because it is not localdatetime, even when we add 2 hours to 23:30 , and will produce 1:30. 

