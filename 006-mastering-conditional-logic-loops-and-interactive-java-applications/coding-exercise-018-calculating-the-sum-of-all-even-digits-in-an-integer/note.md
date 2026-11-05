## Coding Exercise 018: Calculating The Sum Of All Even Digits In An Integer

# Calculating the Sum of All Even Digits in an Integer

## 1. Challenge Requirements

Write a method named **`getEvenDigitSum`** with one parameter:

- **`number`** — An integer (`int`) representing the number to process.

The method must:

1. Examine the digits of the given number.
2. Identify all **even digits**.
3. Calculate the sum of those even digits.
4. Return the calculated sum.
5. Return **`-1`** if `number` is negative, indicating invalid input.

---

## 2. Example Input/Output

| Method Call                  | Expected Return Value | Explanation                     |
|------------------------------|----------------------:|---------------------------------|
| `getEvenDigitSum(123456789)` |                  `20` | 2 + 4 + 6 + 8 = 20              |
| `getEvenDigitSum(252)`       |                   `4` | 2 + 2 = 4                       |
| `getEvenDigitSum(-22)`       |                  `-1` | Negative number → Invalid input |

### Additional Examples

| Method Call              | Expected Return Value | Explanation            |
|--------------------------|----------------------:|------------------------|
| `getEvenDigitSum(13579)` |                   `0` | No even digits         |
| `getEvenDigitSum(2468)`  |                  `20` | 2 + 4 + 6 + 8 = 20     |
| `getEvenDigitSum(0)`     |                   `0` | Zero is an even digit  |
| `getEvenDigitSum(1002)`  |                   `2` | 0 + 0 + 2 = 2          |
| `getEvenDigitSum(8)`     |                   `8` | The only digit is even |

---

## 3. Understanding Even Digits

An **even digit** is a digit divisible by `2` without a remainder.

The even digits are:

**`0, 2, 4, 6, 8`**

The odd digits are:

**`1, 3, 5, 7, 9`**

### How to Check Whether a Digit Is Even

Use the **remainder operator (`%`)**.

```java
digit %2==0
```

Examples:

```java
2%2==0; // true
        4%2==0; // true
        7%2==0; // false
        0%2==0; // true
```

**Important:** The challenge requires checking each individual digit, not whether the entire number is even.

For example, `123` is odd, but it contains the even digit `2`.

---

## 4. Tips for Solving the Challenge

### Tip 1 — Validate the Input

Before processing the number, check whether it is negative.

If `number < 0`, return `-1`.

**Remember:** Zero is a valid input.

### Tip 2 — Initialize a Sum Variable

Create a variable to accumulate the even digits.

```java
int sum = 0;
```

### Tip 3 — Extract the Last Digit

Use the **remainder operator (`%`)** to extract the last digit.

```java
int lastDigit = number % 10;
```

Examples:

```java
1234%10; // 4
        5678%10; // 8
        252%10;  // 2
```

### Tip 4 — Check Whether the Digit Is Even

Use the remainder operator again, this time with `2`.

```java
lastDigit %2==0
```

If the condition is true, add the digit to the running sum.

### Tip 5 — Remove the Last Digit

Use integer division by `10`.

```java
number =number /10;
```

Examples:

```java
1234/10; // 123
        252/10;  // 25
        25/10;   // 2
        2/10;    // 0
```

Java integer division discards the fractional part.

### Tip 6 — Repeat Using a Loop

A **`while` loop** is suitable because the process must continue until all digits have been examined.

For positive integers, repeatedly divide the number by `10` until it becomes `0`.

---

## 5. Step-by-Step Example

Consider:

**`getEvenDigitSum(123456)`**

| Iteration | Current Number | Extracted Digit | Is Even? | Running Sum |
|-----------|---------------:|----------------:|----------|------------:|
| 1         |         123456 |               6 | Yes      |           6 |
| 2         |          12345 |               5 | No       |           6 |
| 3         |           1234 |               4 | Yes      |          10 |
| 4         |            123 |               3 | No       |          10 |
| 5         |             12 |               2 | Yes      |          12 |
| 6         |              1 |               1 | No       |          12 |

After processing all digits:

```text
Even digits: 6, 4, 2

Sum = 6 + 4 + 2 = 12
```

**Expected result: `12`**

---

## 6. Important Java Concepts

| Concept        | Purpose                                       |
|----------------|-----------------------------------------------|
| `int`          | Stores integer values                         |
| `% 10`         | Extracts the last digit                       |
| `% 2`          | Determines whether a digit is even            |
| `/ 10`         | Removes the last digit using integer division |
| `while`        | Repeats the digit-processing steps            |
| `if`           | Checks whether the extracted digit is even    |
| `sum += digit` | Adds an even digit to the accumulated sum     |
| `return`       | Returns the result and exits the method       |

---

## 7. Important Notes

- The method must be named **`getEvenDigitSum`**.
- It must accept exactly one parameter of type **`int`**, named `number`.
- It must return an **`int`**.
- It must be declared **`public static`**.
- Negative numbers must return **`-1`**.
- Only even digits must be included in the sum.
- Zero is an even digit and is a valid input.
- If no even digits exist, return **`0`**.
- Repeated even digits must be counted separately.
- Do **not** add a `main` method to the solution code.

---

## 8. Key Concepts to Practice

1. Input validation.
2. Extracting individual digits using `% 10`.
3. Identifying even digits using `% 2`.
4. Removing digits using integer division.
5. Using `while` loops.
6. Using conditional statements.
7. Accumulating values with `+=`.
8. Handling zero and negative numbers.
9. Returning integer values from methods.

**Challenge Goal:** Implement `getEvenDigitSum(int number)` independently using arithmetic operations, a loop, and
conditional statements.

## solution

```java

public class EvenDigitSum {
    // write code here

    public static int getEvenDigitSum(int number) {

        if (number < 0) return -1;

        int sum = 0;

        while (number > 0) {

            sum += number % 2 == 0 ? number % 10 : 0;

            number /= 10;

        }

        return sum;
    }
}

```