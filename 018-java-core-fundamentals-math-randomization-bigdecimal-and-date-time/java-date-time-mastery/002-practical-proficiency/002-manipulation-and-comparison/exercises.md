# Assignment 003 — Temporal Calculator

**Iteration 2, Lesson 002 — Manipulation and comparison (arithmetic practice)**

Build a reusable calculator that operates on different standard Java temporal types through their shared interfaces. Apply the theory covered in our discussion before continuing to with(), comparisons and sorting.

Use Java 17+ and the standard library only. Place your own Java files in src/ as in the previous exercise. No solution is provided.

## Task 1 — Supported units and arithmetic

Create a class named TemporalCalculator with these methods:

```java
public List<ChronoUnit> supportedUnits(Temporal temporal)
public Temporal add(Temporal temporal, long amount, TemporalUnit unit)
public Temporal subtract(Temporal temporal, long amount, TemporalUnit unit)
```

Requirements:

- Return every supported standard ChronoUnit exactly once, in enum declaration order.
- Use unit support checks, not hardcoded lists, concrete type checks, or exceptions to discover support.
- For add and subtract, use the generic Temporal operations. Return the resulting temporal value rather than assuming the input object is mutated.
- For unsupported units, throw UnsupportedTemporalTypeException (do not silently return the original value or substitute a different unit).
- Use one implementation for LocalDate, LocalTime, LocalDateTime, Instant, and ZonedDateTime.
- Do not equate an estimated duration with an exact time-line duration or manually convert months to days.
- A supported unit does not guarantee that every amount stays within the valid value range; normal date/time exceptions may still propagate.

### Acceptance cases

| Input | Operation | Expected |
| --- | --- | --- |
| LocalDate 2027-01-31 | add 1 MONTHS | 2027-02-28 |
| LocalDate 2028-01-31 | add 1 MONTHS | 2028-02-29 |
| LocalDate 2027-01-10 | subtract -5 DAYS | 2027-01-15 |
| LocalTime 23:30 | add 2 HOURS | 01:30 |
| Instant 2027-01-10T23:30:00Z | add 1 DAYS | 2027-01-11T23:30:00Z |
| LocalDateTime 2027-01-10T23:30 | add 2 HOURS | 2027-01-11T01:30 |
| Berlin ZonedDateTime 2027-01-11T00:30+01:00[Europe/Berlin] | add 2 HOURS | 2027-01-11T02:30+01:00[Europe/Berlin] |
| LocalDate | add 1 HOURS | UnsupportedTemporalTypeException |
| Instant | add 1 MONTHS | UnsupportedTemporalTypeException |

For supportedUnits(), verify at least: DAYS and MONTHS are supported for LocalDate, HOURS is not; HOURS is supported for LocalTime, DAYS is not; DAYS is supported for Instant, WEEKS and MONTHS are not. Preserve order and exclude FOREVER for these classes.

**Start with Task 1 only. Push it and request a review before proceeding.**

## Task 2 — Measure complete units

Add:

```java
public long distance(Temporal start, Temporal end, TemporalUnit unit)
```

For this exercise, callers will provide two temporal objects of the same standard type and a compatible unit. Use the generic until() operation. Preserve the sign and return complete units. Do not manually compute elapsed time, force positive values, infer missing dates, or convert between unrelated temporal types.

| Start | End | Unit | Expected |
| --- | --- | --- | ---: |
| 2027-01-10 | 2027-01-25 | DAYS | 15 |
| 2027-01-10 | 2027-01-25 | WEEKS | 2 |
| 2027-01-25 | 2027-01-10 | WEEKS | -2 |
| 2027-01-31 | 2027-02-28 | MONTHS | 0 |
| 2027-01-15 | 2027-03-15 | MONTHS | 2 |
| 23:30 (LocalTime) | 01:30 (LocalTime) | HOURS | -22 |
| 2027-01-10T23:30 | 2027-01-11T01:30 | HOURS | 2 |
| 10:00 (LocalTime) | 09:30 (LocalTime) | MINUTES | -30 |

Verify one result independently using ChronoUnit.between() and verify an unsupported unit throws UnsupportedTemporalTypeException.

## Task 3 — Main and revision notes

- Construct deterministic inputs in Main (prefer explicit factory methods over now()).
- Write assertions calling your TemporalCalculator methods for the acceptance cases; run with -ea.
- Verify that the original LocalDate remains unchanged, and that adding two months to January 31 directly is different from adding one month twice.
- Test expected exceptions with the try/catch technique from the Temporal Inspector project.
- Print readable output for at least three successful calculations.
- In note.md, explain why Instant supports DAYS but not MONTHS, why month addition and measurement can differ, and why LocalTime cannot infer a midnight crossing.

## Submission and review

Commit and push each task to study/java-date-time-mastery. Do not proceed to the next task before feedback. Comparisons, with() and sorting will be covered after the arithmetic exercise; do not mark the entire lesson complete yet.
