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

Theory introduced; [Temporal Inspector](exercises.md) is the independent practical assignment.

## My notes and examples

Add your explanations, experiments and discovered mistakes here.

[Back to curriculum](../../README.md)
