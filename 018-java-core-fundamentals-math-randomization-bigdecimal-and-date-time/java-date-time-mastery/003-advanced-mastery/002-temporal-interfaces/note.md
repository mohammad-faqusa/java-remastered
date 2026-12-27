# 002 — Temporal interfaces

## Learning objective

Understand Temporal, TemporalAccessor and TemporalAmount method contracts and supported operations.

## Status

Upcoming. Detailed theory and practical exercises will be added when this lesson is reached.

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

