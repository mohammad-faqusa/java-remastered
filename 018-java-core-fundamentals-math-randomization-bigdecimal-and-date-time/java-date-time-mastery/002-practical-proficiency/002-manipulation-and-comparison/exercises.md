# Assignment 003 — Temporal Calculator

**Iteration 2, Lesson 002 — Manipulation and comparison (arithmetic, field replacement and ordering)**

Build a reusable calculator that operates on different standard Java temporal types through their shared interfaces. Apply the theory covered in our discussion, including arithmetic, with(), comparisons and sorting.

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

**Tasks 1–3: arithmetic core passed; see review.md for remaining polish. Continue with Task 4.**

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

## Task 4 — Replace a field

Continue the same TemporalCalculator class:

```java
public Temporal replaceField(Temporal temporal, TemporalField field, long newValue)
```

Use the generic Temporal.with() operation. Preserve the original object; return the result. Do not manually normalize values or convert to a particular concrete temporal type, and do not catch or hide exceptions from the API.

| Input | Field | New value | Expected |
| --- | --- | ---: | --- |
| 2027-01-10 (LocalDate) | DAY_OF_MONTH | 20 | 2027-01-20 |
| 2027-01-31 (LocalDate) | MONTH_OF_YEAR | 2 | 2027-02-28 |
| 2028-02-29 (LocalDate) | YEAR | 2027 | 2027-02-28 |
| 15:30 (LocalTime) | HOUR_OF_DAY | 8 | 08:30 |
| 2027-02-10 (LocalDate) | DAY_OF_MONTH | 29 | DateTimeException |
| Instant.EPOCH | YEAR | 2027 | UnsupportedTemporalTypeException |

Test the successful cases and both expected exceptions in MainTemporalCalculator. Check that the original date remains unchanged. **Complete Task 4 first and request review.**

## Task 5 — Sort and deduplicate by temporal meaning

Create TemporalOrdering with these methods:

```java
public List<ZonedDateTime> sortNaturally(List<ZonedDateTime> events)
public List<ZonedDateTime> sortByInstant(List<ZonedDateTime> events)
public List<ZonedDateTime> uniqueByInstant(List<ZonedDateTime> events)
```

Requirements:

- Return a new list for each method: never modify the input list.
- Natural ordering uses the natural comparator; timeline ordering compares the underlying Instant.
- Preserve the original relative order of events with equal instants in sortByInstant().
- uniqueByInstant() returns one representative per distinct instant in ascending instant order. Keep the first encountered representative when instants are equal. Use a comparator and a TreeSet internally; expose the result as a List, not as a Set with a comparator inconsistent with equals().
- Do not hardcode time zones, input positions or expected outputs.

### Acceptance cases

Create three ZonedDateTime values on 2027-01-10:

- a: 12:00 UTC (instant 12:00Z).
- b: 07:00 America/New_York (instant 12:00Z).
- c: 11:00 UTC (instant 11:00Z).

For input [a, b, c]:

| Method | Expected |
| --- | --- |
| sortNaturally | [c, b, a] |
| sortByInstant | [c, a, b] |
| uniqueByInstant | [c, a] |

Also test a reversed tie order [b, a, c], an empty list, a repeated identical event, and that the input order remains unchanged. In your tests explain why a.equals(b) is false, a.isEqual(b) is true, and their natural comparison is nonzero.

Keep all source files and the learner notes for this lesson under 002-manipulation-and-comparison. Run assertions with -ea and submit for review before starting the next lesson.

## Submission and review

Commit and push each task to study/java-date-time-mastery. Do not proceed to the next task before feedback. Do not mark the entire lesson complete before the review of Tasks 4 and 5.
