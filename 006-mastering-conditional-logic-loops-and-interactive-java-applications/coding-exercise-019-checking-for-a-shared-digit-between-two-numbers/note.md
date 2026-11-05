## Coding Exercise 019: Checking For A Shared Digit Between Two Numbers

# Checking for a Shared Digit Between Two Numbers

## 1. Challenge Requirements

Write a method named **`hasSharedDigit`** with two parameters of type **`int`**.

The method must:

1. Accept two integer numbers.
2. Check that both numbers are within the range **10–99 (inclusive)**.
3. Return **`false`** if either number is outside the valid range.
4. Check whether the two numbers contain at least one common digit.
5. Return **`true`** if at least one digit appears in both numbers.
6. Otherwise, return **`false`**.

---

## 2. Example Input/Output

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `hasSharedDigit(12, 23)` | `true` | The digit `2` appears in both numbers. |
| `hasSharedDigit(9, 99)` | `false` | `9` is outside the valid range of 10–99. |
| `hasSharedDigit(15, 55)` | `true` | The digit `5` appears in both numbers. |

### Additional Examples

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `hasSharedDigit(12, 34)` | `false` | No digits are shared. |
| `hasSharedDigit(25, 52)` | `true` | Both numbers contain `2` and `5`. |
| `hasSharedDigit(11, 21)` | `true` | Both numbers contain `1`. |
| `hasSharedDigit(10, 20)` | `true` | Both numbers contain `0`. |
| `hasSharedDigit(99, 99)` | `true` | Both numbers contain `9`. |
| `hasSharedDigit(10, 99)` | `false` | No digits are shared. |
| `hasSharedDigit(100, 10)` | `false` | `100` is outside the valid range. |

---

## 3. Understanding Shared Digits

Two numbers have a **shared digit** when at least one digit appears in both numbers, regardless of its position.

### Example 1 — Shared Digit

```text
First number:  12
Second number: 23

Digits of 12: 1, 2
Digits of 23: 2, 3

Shared digit: 2

Result: true
```

### Example 2 — No Shared Digits

```text
First number:  14
Second number: 56

Digits of 14: 1, 4
Digits of 56: 5, 6

Shared digits: None

Result: false
```

**Important:** The shared digit does not need to appear in the same position in both numbers.

---

## 4. Tips for Solving the Challenge

### Tip 1 — Validate Both Numbers

Both numbers must be between **10 and 99**, inclusive.

The input is invalid if either number is:

- Less than `10`.
- Greater than `99`.

If either number is invalid, return `false` immediately.

### Tip 2 — Extract the Last Digit

Use the **remainder operator (`%`)** to extract the last digit.

```java
int lastDigit = number % 10;
```

**Examples:**

```java
12 % 10; // 2
23 % 10; // 3
55 % 10; // 5
```

### Tip 3 — Extract the First Digit

Since the numbers are guaranteed to contain exactly two digits after validation, use **integer division (`/`)**.

```java
int firstDigit = number / 10;
```

**Examples:**

```java
12 / 10; // 1
23 / 10; // 2
55 / 10; // 5
```

Java integer division discards the fractional part.

### Tip 4 — Compare All Possible Digit Combinations

Each number contains two digits:

```text
First number:
    firstDigit1
    lastDigit1

Second number:
    firstDigit2
    lastDigit2
```

A shared digit exists if at least one of the following comparisons is true:

1. `firstDigit1 == firstDigit2`
2. `firstDigit1 == lastDigit2`
3. `lastDigit1 == firstDigit2`
4. `lastDigit1 == lastDigit2`

Use the **logical OR operator (`||`)** to combine these comparisons.

**Remember:** Only one comparison needs to be true.

---

## 5. Step-by-Step Example

Consider:

**`hasSharedDigit(25, 52)`**

### Step 1 — Validate the Numbers

```text
25 → Valid (10–99)
52 → Valid (10–99)
```

Both numbers are within the required range.

### Step 2 — Extract the Digits

| Operation | Result |
|---|---:|
| `25 / 10` | 2 |
| `25 % 10` | 5 |
| `52 / 10` | 5 |
| `52 % 10` | 2 |

### Step 3 — Compare the Digits

| Comparison | Result |
|---|---|
| `2 == 5` | `false` |
| `2 == 2` | `true` |
| `5 == 5` | `true` |
| `5 == 2` | `false` |

At least one comparison is true.

**Expected result: `true`**

---

## 6. Understanding the Logical OR Operator

The **logical OR operator (`||`)** returns `true` when at least one condition is true.

### Truth Table

| Condition A | Condition B | A `||` B |
|---|---|---|
| `true` | `true` | `true` |
| `true` | `false` | `true` |
| `false` | `true` | `true` |
| `false` | `false` | `false` |

### Short-Circuit Evaluation

Java uses **short-circuit evaluation** with `||`.

If the first condition evaluates to `true`, Java does not evaluate the remaining conditions because the overall result is already known.

This makes `||` useful when checking several alternative conditions.

---

## 7. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `% 10` | Extracts the last digit |
| `/ 10` | Extracts the first digit of a positive two-digit number |
| `if` | Validates the input |
| `==` | Compares two digits |
| `||` | Returns true if at least one comparison is true |
| `&&` | Checks whether multiple requirements are satisfied |
| `return` | Returns a boolean and terminates the method |

---

## 8. Important Notes

- The method must be named **`hasSharedDigit`**.
- It must accept exactly **two `int` parameters**.
- It must return a **`boolean`**.
- It must be declared **`public static`**.
- Both numbers must be within **10–99 inclusive**.
- If either number is invalid, return **`false`**.
- A shared digit can appear in any position.
- Only one matching digit is required.
- Repeated digits are valid.
- The digit `0` can be shared, provided both complete numbers are within the valid range.
- A loop is **not required** because both numbers contain exactly two digits.
- Do **not** add a `main` method to the solution code.

---

## 9. Key Concepts to Practice

1. Input validation.
2. Extracting digits using `% 10`.
3. Extracting the first digit using `/ 10`.
4. Comparing integer values using `==`.
5. Combining conditions with `||`.
6. Understanding short-circuit evaluation.
7. Using `&&` for validation.
8. Returning boolean values.
9. Handling boundary values such as `10` and `99`.
10. Breaking a problem into smaller logical steps.

**Challenge Goal:** Implement `hasSharedDigit(int firstNumber, int secondNumber)` independently using arithmetic operations, input validation, and logical comparisons.


## solution : 

```java

public class SharedDigit {
    // write code here
    
    public static boolean hasSharedDigit(int a, int b) {
        if (a < 10 || a > 99 || b < 10 | b > 99)
            return false; 
            
        while (a > 0) {
            
            int temp = b; 
            
            while (temp > 0) {
                
                if (temp % 10 == a % 10) 
                    return true; 
                
                temp /= 10; 
            }
            
            a /= 10; 
        }
        
        return false; 
    }
}


```