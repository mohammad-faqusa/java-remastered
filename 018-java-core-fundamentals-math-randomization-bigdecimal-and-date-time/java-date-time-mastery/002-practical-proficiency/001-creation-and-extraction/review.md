# Code review — Assignment 002: Temporal Inspector

**Status: Passed — core learning objectives demonstrated (2026-12-27).**

## Verified results

- Main compiled with Java 17 source/target settings and ran with assertions enabled on OpenJDK 21.
- 12 learner assertions passed.
- 1 expected-exception test passed.
- 20 independent checks passed, including exact supported fields and declaration order for LocalDate, LocalTime, LocalDateTime, Instant and ZonedDateTime, plus integer range and unsupported-field checks.

## Strengths

- Generic inspection using TemporalAccessor, ChronoField.values(), isSupported() and getLong().
- LinkedHashMap preserves declaration order.
- canReadAsInt() checks field support first and then the full valid range.
- Fixed clock and Berlin conversion demonstrate a shared instant with a different calendar day.
- Positive and negative from() conversion tests are correct.
- Revision notes demonstrate the key concepts.

## Remaining polish

The submitted Main does not print the inspection map/loop, does not explicitly assert the fixed clock's exact expected Instant, and its own inspection assertions cover only some of the required inputs. Independent checks covered all five types. The core assignment is accepted rather than delaying the next learning module; keep these testing and reporting improvements in mind. No learner source was changed by the instructor.

Next: [Temporal Calculator](../002-manipulation-and-comparison/exercises.md).
