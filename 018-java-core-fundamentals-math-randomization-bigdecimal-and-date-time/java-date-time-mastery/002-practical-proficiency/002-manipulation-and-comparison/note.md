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

## Manipulation and comparison concepts covered

- with(TemporalField, long) replaces a field; plus/minus use a TemporalUnit.
- Calendar month/year changes may adjust an invalid day, while explicitly setting an invalid day may throw.
- Standard java.time value-based objects should be compared by value, not reference identity.
- ZonedDateTime.isEqual(), isBefore() and isAfter() compare instants; equals() includes the local date-time, offset and zone.
- ZonedDateTime natural ordering compares the instant first, then resolves ties with additional information such as local date-time and zone.
- A stable list sort preserves the input order among equal comparator keys; a TreeSet treats comparison zero as a duplicate.

## Status

Arithmetic core passed ([review](review.md)). Manipulation and comparison theory is covered; [Tasks 4 and 5](exercises.md#task-4--replace-a-field) are the remaining practical exercises.

## Notes and examples

Add your own explanations and code experiments here as we study.

[Back to curriculum](../../README.md)


### Instructor clarification

Months do not have a fixed length of 30 days. plus(1, MONTHS) adjusts an invalid target day; MONTHS.between() measures complete calendar months and can return zero for January 31 to February 28. The learner's original notes are preserved below.


### 3. Final revision questions
1. Why does Instant support DAYS but not MONTHS?
   because days can be converted to seconds
2. Why does adding one month to January 31 produce February 28, while MONTHS.between() returns zero?
   because the first is a chrono field, while the other is chrono unit, and depend on constant month of 30 days
3. Why does measuring the hours between 23:30 and 01:30 using LocalTime return −22 instead of 2?
   because it is not localdatetime, even when we add 2 hours to 23:30 , and will produce 1:30. 

