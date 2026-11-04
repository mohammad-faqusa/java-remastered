## Coding Exercise 014: Computing Month Length With Leap Year Consideration

### Coding Challenge: Computing Month Length With Leap Year Consideration

**Objective**
Create a class with two mathematical methods to determine leap years and calculate the exact number of days in any given month.

**Part 1: `isLeapYear**`
Write a method `isLeapYear` with an `int` parameter named `year`.

* **Validation:** The year must be $\ge 1$ and $\le 9999$. If outside this range, return `false`.
* **Calculation:** A year is a leap year if it is divisible by 4 but not by 100, or it is divisible by 400.
* **Returns:** `true` if it is a leap year, otherwise `false`.

**Part 2: `getDaysInMonth**`
Write a method `getDaysInMonth` with two `int` parameters: `month` and `year`.

* **Validation:** If `month` is $< 1$ or $> 12$, return `-1`. If `year` is $< 1$ or $> 9999$, return `-1`.
* **Calculation:** Return the number of days in the month. February (month 2) has 29 days in a leap year and 28 days otherwise. Use `isLeapYear` to check.

**Constraints**

* Both methods must be `public static`.
* Do not add a `main` method to the solution code.

---

### Your Solution: Enhanced Switch & Guard Clauses

> **Code Review Note:** This is an exceptionally clean solution. You successfully combined **Guard Clauses** (early returns for invalid inputs), an **Enhanced Switch Expression** for $O(1)$ constant-time lookup, and a **Ternary Operator** (`? :`) to handle the conditional leap year logic in a single line.

```java
public class NumberOfDaysInMonth {
    
    public static boolean isLeapYear(int year) {
        // Guard clause for invalid range
        if (year < 1 || year > 9999) 
            return false; 
        
        // Leap year algorithmic logic
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            return true; 
        }
        
        return false; 
    }
    
    public static int getDaysInMonth(int month, int year) {
        // Guard clauses for invalid ranges
        if (month < 1 || month > 12)
            return -1; 
        
        if (year < 1 || year > 9999) 
            return -1; 
        
        // Enhanced switch expression mapping month integers to days
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31; 
            case 2 -> isLeapYear(year) ? 29 : 28; // Ternary operator for concise logic
            case 4, 6, 9, 11 -> 30; 
            default -> -1; // Required for exhaustiveness, even with guard clauses above
        };
    }
}

```