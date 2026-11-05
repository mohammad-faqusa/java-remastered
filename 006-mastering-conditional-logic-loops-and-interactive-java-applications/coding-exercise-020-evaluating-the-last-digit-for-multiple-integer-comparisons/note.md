## Coding Exercise 020: Evaluating The Last Digit For Multiple Integer Comparisons

# Evaluating the Last Digit for Multiple Integer Comparisons

## 1. Challenge Requirements

Write a method named **`hasSameLastDigit`** with three parameters of type **`int`**.

The method must:

1. Accept three integer numbers.
2. Check that all three numbers are within the range **10–1000 (inclusive)**.
3. Return **`false`** if any number is outside the valid range.
4. Extract the **rightmost digit (last digit)** of each number.
5. Compare the last digits of the three numbers.
6. Return **`true`** if at least two numbers share the same last digit.
7. Otherwise, return **`false`**.

You must also create a second method named **`isValid`** to validate the numbers.

---

## 2. Example Input/Output — `hasSameLastDigit`

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `hasSameLastDigit(41, 22, 71)` | `true` | `41` and `71` both end in `1`. |
| `hasSameLastDigit(23, 32, 42)` | `true` | `32` and `42` both end in `2`. |
| `hasSameLastDigit(9, 99, 999)` | `false` | `9` is outside the valid range of 10–1000. |

### Additional Examples

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `hasSameLastDigit(12, 22, 32)` | `true` | All three numbers end in `2`. |
| `hasSameLastDigit(15, 26, 37)` | `false` | All three last digits are different. |
| `hasSameLastDigit(100, 20, 35)` | `true` | `100` and `20` both end in `0`. |
| `hasSameLastDigit(123, 456, 783)` | `true` | `123` and `783` both end in `3`. |
| `hasSameLastDigit(1000, 20, 30)` | `true` | All three numbers end in `0`. |
| `hasSameLastDigit(10, 1001, 20)` | `false` | `1001` exceeds the maximum allowed value. |
| `hasSameLastDigit(-11, 21, 31)` | `false` | Negative numbers are outside the valid range. |

---

## 3. Create the `isValid` Method

Write another method named **`isValid`** with one parameter:

- **`number`** — An integer (`int`) to validate.

The method must:

1. Check whether `number` is greater than or equal to `10`.
2. Check whether `number` is less than or equal to `1000`.
3. Return **`true`** if both conditions are satisfied.
4. Otherwise, return **`false`**.

### Example Input/Output — `isValid`

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `isValid(10)` | `true` | Minimum allowed value |
| `isValid(468)` | `true` | Within the valid range |
| `isValid(1000)` | `true` | Maximum allowed value |
| `isValid(1051)` | `false` | Greater than 1000 |
| `isValid(9)` | `false` | Less than 10 |
| `isValid(-20)` | `false` | Negative number |

---

## 4. Understanding the Challenge

### What Is the Last Digit?

The **last digit**, also called the **rightmost digit**, is the digit at the far right of an integer.

**Examples:**

- `41` → Last digit: `1`
- `132` → Last digit: `2`
- `1000` → Last digit: `0`
- `987` → Last digit: `7`

### What Does "At Least Two Numbers" Mean?

The condition is satisfied when **any two numbers** share the same last digit.

For three numbers, there are three possible comparisons:

1. First number vs. second number.
2. First number vs. third number.
3. Second number vs. third number.

Only **one comparison** needs to be true.

**Important:** All three numbers do not need to have the same last digit.

---

## 5. Tips for Solving the Challenge

### Tip 1 — Validate All Three Numbers

Before comparing digits, call the **`isValid`** method for each number.

All three numbers must satisfy:

```java
number >= 10 && number <= 1000
```

If **any number is invalid**, return `false` immediately.

### Tip 2 — Extract the Last Digit

Use the **remainder operator (`%`)** with `10`.

```java
int lastDigit = number % 10;
```

**Examples:**

```java
41 % 10;   // 1
132 % 10;  // 2
1000 % 10; // 0
```

The remainder after dividing a nonnegative integer by `10` gives its last digit.

### Tip 3 — Compare the Last Digits

After extracting the last digit of each number, compare all possible pairs.

A match exists if:

1. First digit equals second digit.
2. First digit equals third digit.
3. Second digit equals third digit.

Use the **logical OR operator (`||`)** because only one matching pair is required.

### Tip 4 — Return the Result

- Return `true` if at least one pair of last digits matches.
- Return `false` if no pair matches.

A loop is not necessary because there are exactly three numbers to compare.

---

## 6. Step-by-Step Example

Consider:

**`hasSameLastDigit(41, 22, 71)`**

### Step 1 — Validate the Numbers

| Number | Within 10–1000? |
|---|---|
| 41 | Yes |
| 22 | Yes |
| 71 | Yes |

All three numbers are valid.

### Step 2 — Extract the Last Digits

| Number | Operation | Last Digit |
|---|---|---:|
| 41 | `41 % 10` | 1 |
| 22 | `22 % 10` | 2 |
| 71 | `71 % 10` | 1 |

### Step 3 — Compare All Pairs

| Comparison | Result |
|---|---|
| `1 == 2` | `false` |
| `1 == 1` | `true` |
| `2 == 1` | `false` |

At least one comparison is true.

**Expected result: `true`**

---

## 7. Understanding Logical Operators

### Logical AND (`&&`)

The logical AND operator returns `true` only when **both conditions are true**.

It is useful for validating whether a number falls within a range.

```java
number >= 10 && number <= 1000
```

Both comparisons must be true.

### Logical OR (`||`)

The logical OR operator returns `true` when **at least one condition is true**.

It is useful for checking whether any pair of last digits matches.

### Truth Table

| A | B | `A && B` | `A \|\| B` |
|---|---|---|---|
| `true` | `true` | `true` | `true` |
| `true` | `false` | `false` | `true` |
| `false` | `true` | `false` | `true` |
| `false` | `false` | `false` | `false` |

### Short-Circuit Evaluation

Java evaluates logical expressions from left to right.

- With `&&`, Java stops evaluating when it encounters `false`.
- With `||`, Java stops evaluating when it encounters `true`.

For example, if the first two numbers already have matching last digits, Java does not need to evaluate the remaining comparisons in a logical OR expression.

---

## 8. Why Use a Separate `isValid` Method?

Creating a separate validation method follows an important software engineering principle: **separation of responsibilities**.

Each method has a specific purpose:

**`isValid`**

- Checks whether a number is within the permitted range.
- Returns a boolean indicating whether the input is valid.
- Can be reused for all three parameters.

**`hasSameLastDigit`**

- Validates the three inputs by calling `isValid`.
- Extracts the last digits.
- Compares the digits.
- Returns whether a matching pair exists.

This improves code readability, reduces duplicated validation logic, and makes the program easier to maintain.

---

## 9. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `% 10` | Extracts the last digit |
| `>=` | Checks the minimum valid value |
| `<=` | Checks the maximum valid value |
| `&&` | Requires all specified conditions to be true |
| `\|\|` | Requires at least one condition to be true |
| `==` | Compares two integer values |
| `!` | Negates a boolean expression |
| `return` | Returns a value and terminates the method |
| `public static` | Declares methods that can be called without creating an object |

---

## 10. Important Notes

- Create exactly two methods: **`hasSameLastDigit`** and **`isValid`**.
- Both methods must be declared **`public static`**.
- `hasSameLastDigit` must accept exactly three `int` parameters.
- `isValid` must accept exactly one `int` parameter.
- Both methods must return a `boolean`.
- All three numbers must be within **10–1000 inclusive**.
- If any number is invalid, `hasSameLastDigit` must return `false`.
- Only two numbers need to share the same last digit.
- All three numbers may also share the same last digit.
- The digit `0` is a valid last digit.
- Use the `isValid` method to avoid duplicating validation logic.
- A loop is **not required**.
- Do **not** add a `main` method to the solution code.

---

## 11. Key Concepts to Practice

1. Input validation using inclusive ranges.
2. Creating reusable methods.
3. Calling one method from another.
4. Extracting last digits using `% 10`.
5. Comparing integers using `==`.
6. Using logical AND (`&&`).
7. Using logical OR (`||`).
8. Understanding short-circuit evaluation.
9. Handling invalid inputs.
10. Returning boolean values.
11. Separating validation logic from business logic.

**Challenge Goal:** Implement `hasSameLastDigit(int first, int second, int third)` and `isValid(int number)` independently using input validation, arithmetic operations, reusable methods, and logical comparisons.


## solution 

```java


public class LastDigitChecker {
    // write code here

    public static boolean hasSameLastDigit(int a, int b, int c) {
        if(!(isValid(a) && isValid(b) && isValid(c)))
            return false;

        a %= 10;
        b %= 10;
        c %= 10;

        if (a == b || a == c || b == c) return true;

        return false;

    }

    public static boolean isValid(int number) {
        if (number < 10 || number > 1000)
            return false;

        return true;
    }
}

```