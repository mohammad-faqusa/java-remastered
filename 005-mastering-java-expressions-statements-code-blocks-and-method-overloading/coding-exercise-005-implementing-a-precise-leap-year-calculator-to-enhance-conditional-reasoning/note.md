## Coding Exercise 005: Implementing A Precise Leap Year Calculator To Enhance Conditional Reasoning

# Implementing a Precise Leap Year Calculator to Enhance Conditional Reasoning

## 1. Problem Description

Write a method called **`isLeapYear()`** that takes **1 parameter** of type **`int`**, named **`year`**.

The method should determine whether the given year is a leap year and return a `boolean` value.

### Method Signature

```java
public static boolean isLeapYear(int year)
```

### Parameter

**`year`**
- Type: `int`
- Valid range: `1-9999`
- Represents the year to be checked.

### Requirements

1. If `year < 1` or `year > 9999`, return:

   ```java
   false
   ```

2. If the year is within the valid range, determine whether it is a leap year.

3. Return:

   ```java
   true
   ```

   If the year is a leap year.

4. Otherwise, return:

   ```java
   false
   ```

---

## 2. Understanding Leap Years

A **leap year** has **366 days** instead of the usual **365 days**.

To determine whether a year is a leap year, follow these steps:

1. If the year is **evenly divisible by 4**, go to step 2. Otherwise, go to step 5.
2. If the year is **evenly divisible by 100**, go to step 3. Otherwise, go to step 4.
3. If the year is **evenly divisible by 400**, go to step 4. Otherwise, go to step 5.
4. The year **is a leap year** (366 days). Return `true`.
5. The year **is not a leap year** (365 days). Return `false`.

### Leap Year Rules (Simplified)

A year is a leap year if:

- It is **divisible by 4 but not divisible by 100**.
- **OR** it is divisible by **400**.

> **Important:** A year divisible by 100 must also be divisible by 400 to qualify as a leap year.

---

## 3. Examples of Leap Years

### Years That Are NOT Leap Years

```text
1700, 1800, 1900, 2100, 2200, 2300, 2500, 2600
```

**Explanation:**

These years are evenly divisible by `100`, but **not divisible by `400`**.

For example:

```java
1900 % 100 == 0  // true
1900 % 400 == 0  // false
```

Therefore, **1900 is not a leap year**.

### Years That ARE Leap Years

```text
1600, 2000, 2400
```

**Explanation:**

These years are evenly divisible by both `100` and `400`.

For example:

```java
2000 % 100 == 0  // true
2000 % 400 == 0  // true
```

Therefore, **2000 is a leap year**.

---

## 4. Examples of Input/Output

### Example 1: Invalid Year

**Method Call:**

```java
isLeapYear(-1600);
```

**Expected Return Value:**

```java
false
```

**Explanation:** The parameter is outside the valid range `1-9999`.

### Example 2: Valid Leap Year

**Method Call:**

```java
isLeapYear(1600);
```

**Expected Return Value:**

```java
true
```

**Explanation:** `1600` is divisible by `400`, so it is a leap year.

### Example 3: Non-Leap Year

**Method Call:**

```java
isLeapYear(2017);
```

**Expected Return Value:**

```java
false
```

**Explanation:** `2017` is not divisible by `4`, so it is not a leap year.

### Example 4: Leap Year Divisible by 400

**Method Call:**

```java
isLeapYear(2000);
```

**Expected Return Value:**

```java
true
```

**Explanation:** `2000` is divisible by both `100` and `400`, so it is a leap year.

---

## 5. Summary of Test Cases

| Method Call | Expected Result | Reason |
|---|---|---|
| `isLeapYear(-1600)` | `false` | Invalid year |
| `isLeapYear(0)` | `false` | Below valid range |
| `isLeapYear(1)` | `false` | Not divisible by 4 |
| `isLeapYear(1600)` | `true` | Divisible by 400 |
| `isLeapYear(1700)` | `false` | Divisible by 100 but not 400 |
| `isLeapYear(1900)` | `false` | Divisible by 100 but not 400 |
| `isLeapYear(2000)` | `true` | Divisible by 400 |
| `isLeapYear(2017)` | `false` | Not divisible by 4 |
| `isLeapYear(2024)` | `true` | Divisible by 4 but not 100 |
| `isLeapYear(2100)` | `false` | Divisible by 100 but not 400 |
| `isLeapYear(2400)` | `true` | Divisible by 400 |
| `isLeapYear(9999)` | `false` | Not divisible by 4 |
| `isLeapYear(10000)` | `false` | Above valid range |

---

## 6. Java Concepts to Practice

### Remainder Operator `%`

The remainder operator `%` is used to determine whether a number is evenly divisible by another number.

For example:

```java
int year = 2024;

System.out.println(year % 4);   // 0
System.out.println(year % 100); // 24
System.out.println(year % 400); // 24
```

If the remainder is `0`, the number is evenly divisible.

### Comparison Operators

| Operator | Meaning | Example |
|---|---|---|
| `==` | Equal to | `year % 4 == 0` |
| `!=` | Not equal to | `year % 100 != 0` |
| `<` | Less than | `year < 1` |
| `>` | Greater than | `year > 9999` |
| `<=` | Less than or equal to | `year <= 9999` |
| `>=` | Greater than or equal to | `year >= 1` |

### Logical Operators

| Operator | Name | Description |
|---|---|---|
| `&&` | Logical AND | Both conditions must be true |
| `\|\|` | Logical OR | At least one condition must be true |
| `!` | Logical NOT | Reverses a boolean value |

### Conditional Statements

Use `if`, `else if`, and `else` statements to check multiple conditions.

```java
if (condition1) {
    // Execute if condition1 is true
} else if (condition2) {
    // Execute if condition2 is true
} else {
    // Execute if all previous conditions are false
}
```

---

## 7. Tips and Important Notes

**TIP 1:** Validate the year range before checking whether it is a leap year.

**TIP 2:** Use the remainder operator `%` to check divisibility.

**TIP 3:** Pay attention to the special rules for years divisible by `100` and `400`.

**TIP 4:** You can solve the problem using either nested `if-else` statements or combined logical expressions.

**NOTE 1:** The `isLeapYear()` method must be declared as `public static`.

**NOTE 2:** The method must return a `boolean` value.

**NOTE 3:** Only years between `1` and `9999`, inclusive, are valid.

**NOTE 4:** Do not add a `main()` method to the solution code.

---

## 8. Final Requirements Checklist

- [ ] Create `public static boolean isLeapYear(int year)`.
- [ ] Validate that `year` is between `1` and `9999`.
- [ ] Return `false` for invalid years.
- [ ] Check whether the year is divisible by `4`.
- [ ] Check whether the year is divisible by `100`.
- [ ] Check whether the year is divisible by `400`.
- [ ] Return `true` if the year meets the leap year conditions.
- [ ] Return `false` otherwise.
- [ ] Test century years such as `1900`, `2000`, and `2100`.
- [ ] Test boundary values such as `0`, `1`, `9999`, and `10000`.
- [ ] Do not add a `main()` method.


```java

public class LeapYear {
    // write code here
    public static boolean isLeapYear(int year){
        if(year < 1 || year > 9999) return false; 

        if(year % 4 == 0 ){
            if(year % 100 == 0){
                if(year % 400 == 0) return true;
                return false; 
            } else {
                return true;
            }
        }
        return false; 
    }
}


```