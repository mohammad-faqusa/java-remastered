# Assignment 002 — Temporal Inspector

**Iteration 2, Lesson 001 — Creation and extraction**

Build a reusable utility that examines the fields of different temporal objects. Do not implement a separate method for each concrete date/time class.

Use Java 17+ and the standard library only. Place your Java sources under src/ (use package dev.lpa or another consistent package in this independent lesson). No solution is provided.

## Task 1 — Generic field inspection

Create a class named `TemporalInspector` with a method:

```java
public Map<ChronoField, Long> inspect(TemporalAccessor temporal)
```

Requirements:

- Return a map containing every supported standard ChronoField and its actual value.
- Do not include unsupported fields, invent default values for them, or use exceptions as the normal way of discovering support.
- Use a single implementation for LocalDate, LocalTime, LocalDateTime, Instant, and ZonedDateTime.
- Do not use instanceof, switches over concrete classes, or individual getters such as getYear().
- Preserve ChronoField declaration order when iterating over the result (choose an appropriate map).
- Ensure the result contains Long values even if a particular value would fit into an int.

### Acceptance cases for Task 1

| Input | Selected expected entries | Fields that must be absent |
| --- | --- | --- |
| LocalDate representing 1970-01-01 | YEAR = 1970, MONTH_OF_YEAR = 1, DAY_OF_MONTH = 1, EPOCH_DAY = 0, DAY_OF_WEEK = 4 | HOUR_OF_DAY, INSTANT_SECONDS |
| LocalTime representing 15:30:45 | HOUR_OF_DAY = 15, MINUTE_OF_HOUR = 30, SECOND_OF_DAY = 55845, NANO_OF_DAY = 55845000000000 | YEAR, EPOCH_DAY, INSTANT_SECONDS |
| Instant representing 50 seconds after the Unix epoch | INSTANT_SECONDS = 50, NANO_OF_SECOND = 0 | YEAR, HOUR_OF_DAY |
| LocalDateTime representing 2027-01-10T23:30 | YEAR = 2027, HOUR_OF_DAY = 23, MINUTE_OF_HOUR = 30 | INSTANT_SECONDS, OFFSET_SECONDS |
| ZonedDateTime representing 2027-01-11T00:30+01:00[Europe/Berlin] | YEAR = 2027, DAY_OF_MONTH = 11, HOUR_OF_DAY = 0, OFFSET_SECONDS = 3600 | N/A; verify the reported instant seconds match the same global moment |

Start with Task 1 only. Submit for feedback before proceeding.

## Task 2 — Determine safe integer access

Add a method:

```java
public boolean canReadAsInt(TemporalAccessor temporal, ChronoField field)
```

It must return true only if the field is supported and its full valid range on the temporal object fits into a Java int. Do not decide based on the current field value, manually list known fields, or rely on catching runtime exceptions.

| Temporal | Field | Expected |
| --- | --- | --- |
| LocalDate at epoch day zero | YEAR | true |
| LocalDate at epoch day zero | EPOCH_DAY | false |
| LocalDate | HOUR_OF_DAY | false |
| LocalTime at midnight | NANO_OF_DAY | false |
| LocalTime at midnight | NANO_OF_SECOND | true |
| Instant at 50 epoch seconds | INSTANT_SECONDS | false |
| Instant | YEAR | false |

## Task 3 — Create and inspect examples

Create a Main class and use the method families studied in the lesson: of(), parse(), from(), and now(Clock). Construct the acceptance inputs, print readable inspection results, and write assertions for Tasks 1 and 2.

For deterministic creation, use a fixed UTC clock at 2027-01-10T23:30:00Z. Inspect its current Instant and a Berlin ZonedDateTime for the same moment. Check that the global instant remains the same, even though the Berlin calendar day is January 11.

Also test at least two conversions using from(): one that succeeds and one that fails because the source lacks the necessary calendar information. Check the exception type, rather than treating an exception as a successful conversion.

## Submission and review

Run with assertions enabled (-ea). Commit your source files, test assertions, and a short explanation in note.md of why getLong() is important and why isSupported() alone is insufficient for get(). Push to the study branch and request a review.

Do not mark the lesson complete before the instructor reviews the submitted code.
