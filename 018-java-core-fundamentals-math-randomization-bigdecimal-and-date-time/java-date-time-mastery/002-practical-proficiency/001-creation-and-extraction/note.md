# 001 — Creation and extraction

## Learning objective

Understand common factory methods and extract calendar/time information from compatible temporal values without hardcoding their concrete types.

## Concepts covered

- `now()`: current temporal value; use an injected or fixed Clock for deterministic examples.
- `of()`, `from()` and `parse()`: construct a value from explicit components, compatible temporal information, or text.
- `TemporalAccessor`: a common interface does not imply that every field or conversion is supported.
- `ChronoField`: standard temporal fields; use `isSupported()` to check availability before reading.
- `get()` versus `getLong()`: the full supported field range matters, not just the current numeric value. For example, an epoch day of zero still requires `getLong(EPOCH_DAY)` on LocalDate.
- `range(field)` returns a ValueRange. Its `isIntValue()` method indicates whether the full valid range is representable by an int.
- Aligned calendar weeks count blocks of seven days from the first day of the relevant month or year; they need not be ISO calendar weeks.




## Status

Core assignment passed. See the [review](review.md) for verified results and remaining test/reporting polish.

## My notes and examples

Add your explanations, experiments and discovered mistakes here.

[Back to curriculum](../../README.md)

### Revision notes 

### questions : 
1. Why do we need getLong() when we already have get()?
   because some values does not fit to int when using get
2. Why is isSupported() alone insufficient to guarantee safe integer access?
   because is supported test wether the temporal accessor can fit the field of chrono field, but not testing whether it fits to int. 
3. Why can LocalDate.from(ZonedDateTime) succeed while LocalDate.from(Instant) fails?
   because the time zone is not specified. 

### revision questions 