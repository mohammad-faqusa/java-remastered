## Coding Exercise 006: Building A Decimal Comparator To Practice Floating-Point Comparisons In Java

# Building a Decimal Comparator to Practice Floating-Point Comparisons in Java

## 1. Problem Description

Write a method called **`areEqualByThreeDecimalPlaces()`** that has **2 parameters** of type **`double`**.

The method should return a **`boolean`** value indicating whether the two numbers are equal up to three decimal places.

### Method Signature

```java
public static boolean areEqualByThreeDecimalPlaces(double first, double second)
```

### Parameters

1. **`first`**
    - Type: `double`
    - Represents the first decimal number.

2. **`second`**
    - Type: `double`
    - Represents the second decimal number.

### Requirements

1. Compare the two numbers up to **three decimal places**.
2. If they are equal up to three decimal places, return:

   ```java
   true
   ```

3. Otherwise, return:

   ```java
   false
   ```

> **Important:** Compare the numbers by truncating to three decimal places, not by rounding them.

---

## 2. Examples of Input/Output

### Example 1: Equal Negative Decimal Numbers

**Method Call:**

```java
areEqualByThreeDecimalPlaces(-3.1756, -3.175);
```

**Expected Return Value:**

```java
true
```

**Explanation:** The numbers are equal up to three decimal places.

### Example 2: Different Decimal Numbers

**Method Call:**

```java
areEqualByThreeDecimalPlaces(3.175, 3.176);
```

**Expected Return Value:**

```java
false
```

**Explanation:** The numbers are not equal up to three decimal places.

### Example 3: Identical Numbers

**Method Call:**

```java
areEqualByThreeDecimalPlaces(3.0, 3.0);
```

**Expected Return Value:**

```java
true
```

**Explanation:** Both numbers are identical.

### Example 4: Different Signs

**Method Call:**

```java
areEqualByThreeDecimalPlaces(-3.123, 3.123);
```

**Expected Return Value:**

```java
false
```

**Explanation:** The numbers have different signs and are not equal.

---

## 3. Summary of Test Cases

| Method Call | Expected Result |
|---|---|
| `areEqualByThreeDecimalPlaces(-3.1756, -3.175)` | `true` |
| `areEqualByThreeDecimalPlaces(3.175, 3.176)` | `false` |
| `areEqualByThreeDecimalPlaces(3.0, 3.0)` | `true` |
| `areEqualByThreeDecimalPlaces(-3.123, 3.123)` | `false` |

---

## 4. Java Concepts to Practice

### Floating-Point Numbers

In Java, the `double` data type is used to represent floating-point numbers.

```java
double first = 3.175;
double second = 3.176;
```

Floating-point numbers may have more decimal places than required for a particular comparison.

### Type Casting

**Type casting** allows you to convert a value from one data type to another.

For example:

```java
double number = 3.1756;

int converted = (int) number;

System.out.println(converted);
```

**Expected Console Output:**

```text
3
```

When casting a `double` to an `int`, Java discards the fractional part rather than rounding.

### Truncation vs. Rounding

Consider the following example:

```java
double number = 3.1756;

int truncated = (int) number;
long rounded = Math.round(number);

System.out.println("Truncated: " + truncated);
System.out.println("Rounded: " + rounded);
```

**Expected Console Output:**

```text
Truncated: 3
Rounded: 3
```

For this challenge, the goal is to **preserve the first three decimal places without rounding**.

### Comparison Operators

| Operator | Meaning | Example |
|---|---|---|
| `==` | Equal to | `a == b` |
| `!=` | Not equal to | `a != b` |
| `<` | Less than | `a < b` |
| `>` | Greater than | `a > b` |

---

## 5. Tips and Important Notes

**TIP 1:** Use paper and pencil to understand how the first three decimal places should be compared.

**TIP 2:** Use type casting to convert floating-point numbers into integers after shifting the decimal point.

**TIP 3:** Be careful when handling negative numbers.

**TIP 4:** Do not use rounding because the problem requires comparing the numbers up to three decimal places without rounding.

**NOTE 1:** The `areEqualByThreeDecimalPlaces()` method must be declared as `public static`.

**NOTE 2:** The method must return a `boolean` value.

**NOTE 3:** Both parameters must be of type `double`.

**NOTE 4:** Do not add a `main()` method to the solution code.

---

## 6. Final Requirements Checklist

- [ ] Create `public static boolean areEqualByThreeDecimalPlaces(double first, double second)`.
- [ ] Accept two parameters of type `double`.
- [ ] Compare both numbers up to three decimal places.
- [ ] Use type casting.
- [ ] Do not round the numbers.
- [ ] Return `true` when the numbers match up to three decimal places.
- [ ] Return `false` otherwise.
- [ ] Handle positive and negative numbers correctly.
- [ ] Test identical numbers and numbers with different signs.
- [ ] Do not add a `main()` method.


```java

public class DecimalComparator {
    // write code here
    public static boolean areEqualByThreeDecimalPlaces(double number1, double number2){

        return ((int)(number1 * 1000) == (int)(number2 * 1000)); 
    }
}


```