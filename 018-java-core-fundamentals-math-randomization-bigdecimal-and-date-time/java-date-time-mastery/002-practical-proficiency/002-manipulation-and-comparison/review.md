# Code review — Assignment 003: Temporal Calculator

## Arithmetic portion — passed (2026-12-27)

- The submitted MainTemporalCalculator was compiled and executed with assertions enabled; 15 learner assertions and two expected-exception tests passed.
- Earlier separate independent reviews of the same method implementations passed nine supported-unit/order checks, fourteen arithmetic checks and eleven distance checks.
- supportedUnits() preserves ChronoUnit declaration order and uses generic support checks.
- add(), subtract() and distance() delegate correctly to the generic Java temporal operations.
- Calendar and timeline arithmetic misconceptions were discussed and corrected during oral review.

Remaining polish: move the two source files from 001-creation-and-extraction/src into this lesson's src directory; add the missing acceptance assertions and readable calculation output if desired. Correct the learner's revision note about months: a month is not treated as a fixed 30 days. The instructor has not modified the learner's Java source or rewritten the learner's original revision answers.

## Manipulation and comparison portion — awaiting submission

with(), comparison and ordering theory and oral exercises covered. Next: [Task 4 — Replace a field](exercises.md#task-4--replace-a-field), then Task 5. The full lesson remains in progress.
