# Code review — Assignment 001

Status: Passed (orientation; not a claim of permanent mastery).

- Reviewed implementation: Employee.java, EmployeeService.java and Main.java in src/dev/lpa. The reviewed Main.java blob is `fabd9771386cf734eacc04875f12c3ffbb20f007`.
- Learner acceptance tests: Berlin and Tokyo, five assertions each; all ten passed with assertions enabled.
- Independent checks: leap-day contract, month-end contract, fractional work duration, midnight rollover, fixed clock repeatability, and formatting preserving the original instant; all six passed. The submitted tests were also run under a different JVM default time zone.
- Execution environment: Java 21 compiler/runtime targeting Java 17 source/bytecode; a Java 17 runtime was not separately tested.
- Strengths: appropriate temporal modeling, constructor-injected Clock, calendar/elapsed arithmetic, regional conversion, and formatting.
- Improvements: finish the design explanations in note.md; include the independent edge cases in the learner test suite; remove obsolete commented code.
- Assessment: 94/100 (modeling and understanding 17/20, correctness 30/30, API selection 15/15, edge cases 15/15, code quality 9/10, testing 8/10).
- Next: Iteration 2, creation and extraction — Temporal Inspector.
