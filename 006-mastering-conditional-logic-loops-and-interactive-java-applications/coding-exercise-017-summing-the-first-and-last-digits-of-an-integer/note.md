## Coding Exercise 017: Summing The First And Last Digits Of An Integer
# Summing the First and Last Digits of an Integer

## 1. Challenge Requirements

Write a method named **`sumFirstAndLastDigit`** with one parameter:

- **`number`** — An integer (`int`) representing the number to process.

The method must:

1. Find the **first digit** of the given number.
2. Find the **last digit** of the given number.
3. Use a **loop** to determine the first digit.
4. Calculate the sum of the first and last digits.
5. Return the calculated sum.
6. Return **`-1`** if `number` is negative, indicating invalid input.

---

## 2. Example Input/Output

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `sumFirstAndLastDigit(252)` | `4` | First digit = 2, last digit = 2 → 2 + 2 = 4 |
| `sumFirstAndLastDigit(257)` | `9` | First digit = 2, last digit = 7 → 2 + 7 = 9 |
| `sumFirstAndLastDigit(0)` | `0` | First digit = 0, last digit = 0 → 0 + 0 = 0 |
| `sumFirstAndLastDigit(5)` | `10` | First digit = 5, last digit = 5 → 5 + 5 = 10 |
| `sumFirstAndLastDigit(-10)` | `-1` | Negative number → Invalid input |

---

## 3. Understanding the Challenge

### What Is the First Digit?

The **first digit** is the leftmost digit of a number.

**Examples:**

- `252` → First digit: `2`
- `9876` → First digit: `9`
- `5` → First digit: `5`

### What Is the Last Digit?

The **last digit** is the rightmost digit of a number.

**Examples:**

- `252` → Last digit: `2`
- `9876` → Last digit: `6`
- `5` → Last digit: `5`

**Important:** If a number contains only one digit, that digit is considered both the first and last digit.

---

## 4. Tips for Solving the Challenge

### Tip 1 — Validate the Input

Before processing the number, check whether it is negative.

If `number < 0`, return `-1`.

**Remember:** Zero is a valid input.

### Tip 2 — Extract the Last Digit

Use the **remainder operator (`%`)** to extract the last digit.

```java
int lastDigit = number % 10;
```

**Examples:**

```java
252 % 10;  // 2
257 % 10;  // 7
9876 % 10; // 6
```

### Tip 3 — Find the First Digit Using a Loop

Use **integer division (`/`)** to remove digits from the right side of the number.

**Example:**

```text
257 / 10 = 25
25 / 10  = 2
```

Once only one digit remains, you have found the first digit.

A `while` loop is suitable for this operation.

### Tip 4 — Calculate the Sum

After obtaining both digits, add them together and return the result.

**Example:**

```text
Number:     257
First digit: 2
Last digit:  7

Sum = 2 + 7 = 9
```

---

## 5. Step-by-Step Example

Consider the number **`9876`**.

### Finding the Last Digit

```text
9876 % 10 = 6
```

Therefore, the last digit is `6`.

### Finding the First Digit

| Iteration | Current Number | Operation | Result |
|---|---:|---|---:|
| 1 | 9876 | 9876 / 10 | 987 |
| 2 | 987 | 987 / 10 | 98 |
| 3 | 98 | 98 / 10 | 9 |

The first digit is `9`.

### Calculating the Sum

```text
First digit = 9
Last digit  = 6

Sum = 9 + 6 = 15
```

**Expected result:** `15`

---

## 6. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `%` | Extracts the last digit |
| `/` | Removes the last digit using integer division |
| `while` | Repeats an operation until a condition is no longer satisfied |
| `return` | Returns a value and terminates the method |
| `<` | Checks whether the input is negative |

---

## 7. Important Notes

- The method must be named **`sumFirstAndLastDigit`**.
- It must accept exactly one parameter of type **`int`**, named `number`.
- It must return an **`int`**.
- It must be declared **`public static`**.
- A **loop must be used** to find the first digit.
- Negative numbers must return **`-1`**.
- Zero is a valid input and must return **`0`**.
- Single-digit numbers must have their digit counted twice.
- Do **not** add a `main` method to the solution code.

---

## 8. Key Concepts to Practice

1. Input validation.
2. The remainder operator `%`.
3. Integer division `/`.
4. `while` loops.
5. Extracting digits from integers.
6. Handling single-digit numbers.
7. Handling zero.
8. Returning integer values from methods.

**Challenge Goal:** Implement `sumFirstAndLastDigit(int number)` independently using arithmetic operations and a loop.



## solution 

```java

public class FirstLastDigitSum {
    // write code here
    
    public static int sumFirstAndLastDigit(int number) {
        if (number < 0) 
        return -1; 
        
        int firstDigit = number % 10; 
        
        int lastDigit = number;
        
        
        
        while (lastDigit > 0) {
            if (lastDigit / 10 == 0) 
                break; 
            lastDigit /= 10; 
        }
        
        return firstDigit + lastDigit; 
    }
}


```