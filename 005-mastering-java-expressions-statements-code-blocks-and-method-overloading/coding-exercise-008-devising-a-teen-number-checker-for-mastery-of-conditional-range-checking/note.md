## Coding Exercise 008: Devising A Teen Number Checker For Mastery Of Conditional Range Checking

# Devising a Teen Number Checker for Mastery of Conditional Range Checking

## 1. Problem Description

A number is considered a **"teen"** if it is within the range **13–19 (inclusive)**.

You need to implement two methods:

1. `hasTeen()` — Checks whether at least one of three numbers is a teen.
2. `isTeen()` — Checks whether a single number is a teen.

Both methods must return a `boolean` value.

---

## 2. Create the `hasTeen()` Method

Write a method named **`hasTeen()`** that has **3 parameters** of type **`int`**.

### Method Signature

```java
public static boolean hasTeen(int first, int second, int third)
```

### Parameters

1. **`first`**
    - Type: `int`
    - Represents the first number.

2. **`second`**
    - Type: `int`
    - Represents the second number.

3. **`third`**
    - Type: `int`
    - Represents the third number.

### Requirements

1. Check whether **at least one** parameter is within the range `13–19`, inclusive.
2. If at least one parameter is a teen, return:

   ```java
   true
   ```

3. Otherwise, return:

   ```java
   false
   ```

### Examples of Input/Output

#### Example 1: Third Parameter Is a Teen

**Method Call:**

```java
hasTeen(9, 99, 19);
```

**Expected Return Value:**

```java
true
```

**Explanation:** `19` is within the range `13–19`.

#### Example 2: Second Parameter Is a Teen

**Method Call:**

```java
hasTeen(23, 15, 42);
```

**Expected Return Value:**

```java
true
```

**Explanation:** `15` is within the range `13–19`.

#### Example 3: No Teen Numbers

**Method Call:**

```java
hasTeen(22, 23, 34);
```

**Expected Return Value:**

```java
false
```

**Explanation:** None of the numbers `22`, `23`, or `34` are within the range `13–19`.

---

## 3. Create the `isTeen()` Method

Write another method named **`isTeen()`** that has **1 parameter** of type **`int`**.

### Method Signature

```java
public static boolean isTeen(int number)
```

### Parameter

**`number`**
- Type: `int`
- Represents the number to check.

### Requirements

1. Check whether `number` is within the range `13–19`, inclusive.
2. If the number is within the range, return:

   ```java
   true
   ```

3. Otherwise, return:

   ```java
   false
   ```

### Examples of Input/Output

#### Example 1: Number Outside the Teen Range

**Method Call:**

```java
isTeen(9);
```

**Expected Return Value:**

```java
false
```

**Explanation:** `9` is not within the range `13–19`.

#### Example 2: Number at the Lower Boundary

**Method Call:**

```java
isTeen(13);
```

**Expected Return Value:**

```java
true
```

**Explanation:** `13` is within the range `13–19`, including the lower boundary.

---

## 4. Summary of Test Cases

### `hasTeen()` Test Cases

| Method Call | Expected Result | Reason |
|---|---|---|
| `hasTeen(9, 99, 19)` | `true` | Third parameter is a teen |
| `hasTeen(23, 15, 42)` | `true` | Second parameter is a teen |
| `hasTeen(22, 23, 34)` | `false` | No teen numbers |
| `hasTeen(13, 20, 30)` | `true` | First parameter is a teen |
| `hasTeen(12, 20, 30)` | `false` | All numbers outside the range |
| `hasTeen(13, 15, 19)` | `true` | All three numbers are teens |
| `hasTeen(-13, 0, 20)` | `false` | No teen numbers |

### `isTeen()` Test Cases

| Method Call | Expected Result | Reason |
|---|---|---|
| `isTeen(9)` | `false` | Below teen range |
| `isTeen(12)` | `false` | Below lower boundary |
| `isTeen(13)` | `true` | Lower boundary |
| `isTeen(15)` | `true` | Within teen range |
| `isTeen(19)` | `true` | Upper boundary |
| `isTeen(20)` | `false` | Above upper boundary |
| `isTeen(-15)` | `false` | Negative number |

---

## 5. Java Concepts to Practice

### Range Checking

To check whether a number belongs to an inclusive range, use comparison operators.

**Java Example:**

```java
int number = 15;

boolean inRange = number >= 13 && number <= 19;

System.out.println(inRange);
```

**Expected Console Output:**

```text
true
```

### Logical AND Operator (`&&`)

The `&&` operator returns `true` only when **both conditions are true**.

**Java Example:**

```java
int number = 15;

boolean condition1 = number >= 13;
boolean condition2 = number <= 19;

boolean result = condition1 && condition2;

System.out.println(result);
```

**Expected Console Output:**

```text
true
```

### Logical OR Operator (`||`)

The `||` operator returns `true` when **at least one condition is true**.

**Java Example:**

```java
boolean first = false;
boolean second = true;
boolean third = false;

boolean result = first || second || third;

System.out.println(result);
```

**Expected Console Output:**

```text
true
```

### Comparison Operators

| Operator | Meaning | Example |
|---|---|---|
| `>=` | Greater than or equal to | `number >= 13` |
| `<=` | Less than or equal to | `number <= 19` |
| `>` | Greater than | `number > 13` |
| `<` | Less than | `number < 19` |
| `==` | Equal to | `number == 15` |
| `!=` | Not equal to | `number != 15` |

---

## 6. Understanding Inclusive Boundaries

The range **13–19 (inclusive)** includes both endpoints.

```text
12  → false
13  → true
14  → true
15  → true
16  → true
17  → true
18  → true
19  → true
20  → false
```

**Important:** Use `>=` and `<=` instead of `>` and `<` when checking inclusive boundaries.

---

## 7. Tips and Important Notes

**TIP 1:** Use the logical AND operator `&&` to check whether a single number is within the teen range.

**TIP 2:** Use the logical OR operator `||` to check whether at least one of three numbers satisfies the condition.

**TIP 3:** Consider reusing the `isTeen()` method inside `hasTeen()` to avoid duplicating the range-checking logic.

**TIP 4:** Test boundary values carefully, especially `12`, `13`, `19`, and `20`.

**NOTE 1:** Both methods must be declared as `public static`.

**NOTE 2:** Both methods must return a `boolean` value.

**NOTE 3:** The range `13–19` is inclusive.

**NOTE 4:** Do not add a `main()` method to the solution code.

---

## 8. Final Requirements Checklist

### `hasTeen()`

- [ ] Create `public static boolean hasTeen(int first, int second, int third)`.
- [ ] Accept three parameters of type `int`.
- [ ] Check whether at least one parameter is between `13` and `19`.
- [ ] Return `true` if at least one parameter is a teen.
- [ ] Return `false` otherwise.
- [ ] Use logical operators appropriately.

### `isTeen()`

- [ ] Create `public static boolean isTeen(int number)`.
- [ ] Accept one parameter of type `int`.
- [ ] Check whether the parameter is within `13–19`, inclusive.
- [ ] Return `true` if the number is a teen.
- [ ] Return `false` otherwise.
- [ ] Handle boundary values correctly.

### General Requirements

- [ ] Declare both methods as `public static`.
- [ ] Use `boolean` as the return type.
- [ ] Test all provided examples.
- [ ] Do not add a `main()` method.


```java

public class TeenNumberChecker {
    // write code here

    public static boolean isTeen(int num){
        return (num >= 13 && num <= 19);
    }
    public static boolean hasTeen(int num1, int num2, int num3){

        return isTeen(num1) || isTeen(num2) || isTeen(num3);
    }
}


```