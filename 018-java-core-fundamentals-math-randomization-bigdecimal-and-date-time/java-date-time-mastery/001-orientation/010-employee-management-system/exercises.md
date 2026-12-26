# Assignment 001 — Employee Management System

**Iteration:** 1 (Orientation)  
**Language:** Java 17+  
**Estimated effort:** 45–90 minutes  
**Status:** Awaiting implementation

## Scenario

A small company operates in different regions. Design a simple employee model and service that represent business dates, working schedules, contracts, registration events and interviews with appropriate Java date/time types.

Do not use Spring Boot, databases, frameworks, or a graphical interface. Use plain Java. You may consult the standard Java API documentation for method signatures; write the implementation yourself.

## Step 1 — Model the employee

Create an `Employee` class or record. Choose the most appropriate Java temporal type for each field based on the requirements, not on what is easiest to print.

| Field | Requirement |
| --- | --- |
| id | Unique human-readable employee ID |
| name | Employee name |
| birthDate | Calendar date only |
| dailyStartTime | Usual local time of day, independent of date |
| officeZone | Region-based time zone with its rules, e.g. Europe/Berlin |
| registeredAt | Exact registration moment on the global timeline |
| dailyWorkingLength | Expected elapsed work length, such as 8 hours |
| contractStartDate | Calendar date on which employment begins |
| contractLength | Calendar-based length, such as 6 months |
| localInterviewDateTime | Interview calendar date and time in the office's local time; zone stored separately |

Avoid using String or numeric timestamps to store temporal fields. Provide an explanation for your choices in note.md (one short sentence per temporal field).

## Step 2 — Implement EmployeeService

Use an injected time source to make registration deterministic. The constructor should accept a `Clock`. You choose how to represent the input to employee creation; creation must assign registeredAt using the injected clock, not an independent call to the system clock.

Implement these behaviors (method names may vary, but make them easy to identify):

1. Create an employee whose registeredAt is determined by the injected clock.
2. Calculate the contract's end date by adding its calendar length to the start date. The end date is exclusive: a six-month contract starting January 1 ends July 1.
3. Calculate the nominal local work end time by adding the working length to the daily start time. For this orientation assignment, assume the clock time simply wraps at midnight; actual dated/DST-aware shift tracking comes later.
4. Convert an employee's local interview time using the office's regional zone to a global moment.
5. Format the registration event in the employee's office zone using the pattern `dd/MM/uuuu HH:mm:ss`. Return a String; do not change stored registration data.

For this assignment, interview times are valid and unambiguous local times. DST gap/overlap resolution and complex employee validation will be covered later.

## Step 3 — Demonstrate and check

Create a Main class that builds two employees, runs the behaviors above and prints useful results. Use fixed clocks, not the actual current time. Create a simple test class or use Java assertions with `-ea` so the expected results are checked rather than merely displayed.

### Acceptance case A — Berlin employee

| Input | Value |
| --- | --- |
| id | E001 |
| name | Alex |
| birthDate | 2000-05-15 |
| dailyStartTime | 08:00 |
| officeZone | Europe/Berlin |
| Fixed clock instant (UTC) | 2027-01-10T09:15:00Z |
| dailyWorkingLength | 8 hours |
| contractStartDate | 2027-01-01 |
| contractLength | 6 calendar months |
| localInterviewDateTime | 2027-01-11T10:00 |

Expected results:

| Behavior | Expected |
| --- | --- |
| Registration instant | 2027-01-10T09:15:00Z |
| Contract end date | 2027-07-01 |
| Nominal work end time | 16:00 |
| Interview global instant | 2027-01-11T09:00:00Z |
| Formatted local registration | 10/01/2027 10:15:00 |

### Acceptance case B — Tokyo employee, midnight rollover

| Input | Value |
| --- | --- |
| id | E002 |
| name | Sam |
| birthDate | 1999-08-12 |
| dailyStartTime | 23:00 |
| officeZone | Asia/Tokyo |
| Fixed clock instant (UTC) | 2027-01-10T16:00:00Z |
| dailyWorkingLength | 2 hours |
| contractStartDate | 2027-02-01 |
| contractLength | 1 calendar month |
| localInterviewDateTime | 2027-01-12T10:00 |

Expected results:

| Behavior | Expected |
| --- | --- |
| Registration instant | 2027-01-10T16:00:00Z |
| Contract end date | 2027-03-01 |
| Nominal work end time | 01:00 |
| Interview global instant | 2027-01-12T01:00:00Z |
| Formatted local registration | 11/01/2027 01:00:00 |

Also show that two registrations through the same fixed clock produce the same registration instant, and that formatting does not alter the original temporal value. Explain why the second work end time alone doesn't tell us which date the shift ends on.

## Submission

Place your Java files under src/. Keep class and package names consistent. Commit your code, design notes, and tests (not generated .class files, IDE caches, or build output) on the study branch. Push it, then tell the instructor the commit SHA or that it is ready for review. Do not merge to main before review.

## Review rubric

| Criterion | Weight |
| --- | ---: |
| Conceptual explanations and domain modeling | 20% |
| Correct implementation | 30% |
| Appropriate API selection | 15% |
| Boundary cases and precision of assumptions | 15% |
| Readability and design | 10% |
| Reproducible tests | 10% |

Target: 90% after feedback and refactoring. The instructor will review your actual implementation before advancing.
