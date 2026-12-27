# Java Date and Time Mastery

A spiral curriculum for Java 17+: orientation, practical proficiency, advanced mastery, production engineering, and capstone projects. This supplements the existing section 018 lectures and the earlier project under `projects/DateAndTimeAPI` without replacing either.

## Current checkpoint

- Orientation assessment passed (94/100): 10 learner assertions and 6 independent assertions passed. [Review](001-orientation/010-employee-management-system/review.md).
- Temporal Inspector passed: 12 learner assertions, 1 expected-exception test and 20 independent checks. [Review](002-practical-proficiency/001-creation-and-extraction/review.md).
- **Current task:** [Practical proficiency — Temporal Calculator](002-practical-proficiency/002-manipulation-and-comparison/exercises.md).
- Next: Implement Task 1 (supported units and arithmetic), submit for review, then measure complete units and test edge cases.

## How to study

For each lesson: theory → demonstration → assignment → independent implementation → GitHub submission → code review → refactoring → spaced revision. The instructor provides the next task; the learner does not need to memorize the roadmap. A completed assignment is not the same as permanent mastery: later passes revisit concepts at increasing depth.

Use the exercise requirements, not a prewritten solution. Future lesson folders contain learning objectives; detailed exercises and review files are added when reached. Write your own source files, run the acceptance cases, and push your work to the study branch. Do not mark future work complete before review.

## Curriculum index

### 001 — Orientation

- [001 Temporal modeling](001-orientation/001-fundamental-concepts/note.md) — theory covered; orientation assessment passed
- [002 Local date and time](001-orientation/002-local-date-and-time/note.md) — theory covered; orientation assessment passed
- [003 Instant and timestamps](001-orientation/003-instant-and-timestamps/note.md) — theory covered; orientation assessment passed
- [004 Zones and offsets](001-orientation/004-zones-and-offsets/note.md) — theory covered; orientation assessment passed
- [005 Temporal amounts](001-orientation/005-temporal-amounts/note.md) — theory covered; orientation assessment passed
- [006 Formatting and parsing](001-orientation/006-formatting-and-parsing/note.md) — theory covered; orientation assessment passed
- [007 Temporal abstractions](001-orientation/007-temporal-abstractions/note.md) — theory covered; orientation assessment passed
- [008 Additional temporal types](001-orientation/008-additional-temporal-types/note.md) — theory covered; orientation assessment passed
- [009 Clocks and legacy API](001-orientation/009-clocks-and-legacy-api/note.md) — theory covered; orientation assessment passed
- [x] [010 Employee Management System — assessment](001-orientation/010-employee-management-system/exercises.md)

### 002 — Practical proficiency

- [x] [001 Creation and extraction](002-practical-proficiency/001-creation-and-extraction/note.md) — passed; [Temporal Inspector review](002-practical-proficiency/001-creation-and-extraction/review.md)
- [002 Manipulation and comparison](002-practical-proficiency/002-manipulation-and-comparison/note.md) — in progress; [Temporal Calculator exercise](002-practical-proficiency/002-manipulation-and-comparison/exercises.md)
- [003 Date and time conversions](002-practical-proficiency/003-date-time-conversions/note.md) — upcoming
- [004 Date and time calculations](002-practical-proficiency/004-date-time-calculations/note.md) — upcoming
- [005 Formatting and validation](002-practical-proficiency/005-formatting-and-validation/note.md) — upcoming
- [006 Practical challenges](002-practical-proficiency/006-practical-challenges/note.md) — upcoming

### 003 — Advanced mastery

- [001 API architecture](003-advanced-mastery/001-api-architecture/note.md) — upcoming
- [002 Temporal interfaces](003-advanced-mastery/002-temporal-interfaces/note.md) — upcoming
- [003 Fields and units](003-advanced-mastery/003-fields-and-units/note.md) — upcoming
- [004 Adjusters and queries](003-advanced-mastery/004-adjusters-and-queries/note.md) — upcoming
- [005 Daylight saving time](003-advanced-mastery/005-daylight-saving-time/note.md) — upcoming
- [006 Precision and boundaries](003-advanced-mastery/006-precision-and-boundaries/note.md) — upcoming
- [007 Localization and chronology](003-advanced-mastery/007-localization-and-chronology/note.md) — upcoming
- [008 Deterministic testing](003-advanced-mastery/008-deterministic-testing/note.md) — upcoming

### 004 — Production engineering

- [001 REST APIs and JSON](004-production-engineering/001-rest-apis-and-json/note.md) — upcoming
- [002 Database and JPA](004-production-engineering/002-database-and-jpa/note.md) — upcoming
- [003 Expiration and validity](004-production-engineering/003-expiration-and-validity/note.md) — upcoming
- [004 Scheduling](004-production-engineering/004-scheduling/note.md) — upcoming
- [005 Common production bugs](004-production-engineering/005-common-production-bugs/note.md) — upcoming

### 005 — Capstone projects

- [001 Employee attendance system](005-capstone-projects/001-employee-attendance-system/note.md) — upcoming
- [002 Subscription management system](005-capstone-projects/002-subscription-management-system/note.md) — upcoming
- [003 International booking system](005-capstone-projects/003-international-booking-system/note.md) — upcoming

## Review rules

Assess conceptual and API selection (35%), correct implementation (30%), edge cases (15%), code quality (10%) and testing (10%). Aim for 90% on substantial assignments after revision. A score must be based on submitted code; do not mark any stage complete until the assessment has been reviewed.
