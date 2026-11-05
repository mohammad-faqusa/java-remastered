## Coding Exercise 021: Listing All Factors Of A Given Number

# Listing All Factors of a Given Number

## 1. Challenge Requirements

Write a method named **`printFactors`** with one parameter:

- **`number`** — An integer (`int`) representing the number whose factors need to be printed.

The method must:

1. Accept one integer parameter named `number`.
2. Check whether `number` is less than `1`.
3. Print **`"Invalid Value"`** if `number < 1`.
4. Otherwise, find all factors of the given number.
5. Print every factor of the number.
6. Use a **`for` loop** or **`while` loop** to find the factors.

---

## 2. Example Input/Output

| Method Call | Expected Output |
|---|---|
| `printFactors(6)` | `1 2 3 6` |
| `printFactors(32)` | `1 2 4 8 16 32` |
| `printFactors(10)` | `1 2 5 10` |
| `printFactors(-1)` | `Invalid Value` |

### Additional Examples

| Method Call | Expected Output |
|---|---|
| `printFactors(1)` | `1` |
| `printFactors(7)` | `1 7` |
| `printFactors(12)` | `1 2 3 4 6 12` |
| `printFactors(25)` | `1 5 25` |
| `printFactors(0)` | `Invalid Value` |

---

## 3. Understanding Factors

A **factor** of a number is an integer that divides the number exactly, without leaving a remainder.

### Example 1 — Factors of 6

The number `6` can be divided evenly by:

- `1` → 6 ÷ 1 = 6
- `2` → 6 ÷ 2 = 3
- `3` → 6 ÷ 3 = 2
- `6` → 6 ÷ 6 = 1

Therefore, the factors of `6` are:

```text
1 2 3 6
```

### Example 2 — Factors of 10

```text
10 / 1 = 10
10 / 2 = 5
10 / 5 = 2
10 / 10 = 1
```

Therefore, the factors of `10` are:

```text
1 2 5 10
```

**Important:** Every positive integer has at least two factors, `1` and itself, except `1`, which has only one positive factor.

---

## 4. Tips for Solving the Challenge

### Tip 1 — Validate the Input

Before finding the factors, check whether the input is valid.

If `number < 1`, print:

```text
Invalid Value
```

Zero and negative numbers are considered invalid for this challenge.

### Tip 2 — Use the Remainder Operator `%`

The remainder operator determines whether one number divides another without leaving a remainder.

A number `i` is a factor of `number` when:

```java
number % i == 0
```

**Examples:**

```java
6 % 2 == 0;  // true
6 % 4 == 0;  // false
10 % 5 == 0; // true
10 % 3 == 0; // false
```

If the remainder is `0`, the divisor is a factor.

### Tip 3 — Use a Loop

Use a `for` loop or `while` loop to examine possible factors.

The loop should:

1. Start checking from `1`.
2. Continue through the given number, inclusive.
3. Test whether each candidate divides the number evenly.
4. Print the candidate if the remainder is `0`.

**Important:** Start from `1`, not `0`, because division by zero is undefined and using `% 0` with integers causes an `ArithmeticException` in Java.

### Tip 4 — Print Only Valid Factors

Not every integer between `1` and `number` is a factor.

Only print numbers that satisfy:

```java
number % i == 0
```

### Tip 5 — Stop After Invalid Input

If the input is invalid, the method should print `"Invalid Value"` and avoid executing the factor-finding logic.

Because the method returns `void`, you can use an early `return` to exit the method.

---

## 5. Step-by-Step Example

Consider:

**`printFactors(12)`**

The loop checks every integer from `1` to `12`.

| Iteration | Candidate (`i`) | `12 % i` | Is Factor? |
|---|---:|---:|---|
| 1 | 1 | 0 | Yes |
| 2 | 2 | 0 | Yes |
| 3 | 3 | 0 | Yes |
| 4 | 4 | 0 | Yes |
| 5 | 5 | 2 | No |
| 6 | 6 | 0 | Yes |
| 7 | 7 | 5 | No |
| 8 | 8 | 4 | No |
| 9 | 9 | 3 | No |
| 10 | 10 | 2 | No |
| 11 | 11 | 1 | No |
| 12 | 12 | 0 | Yes |

### Expected Output

```text
1 2 3 4 6 12
```

---

## 6. Understanding the Difference Between Factors and Multiples

### Factors

Factors are numbers that divide another number exactly.

**Example:**

Factors of `12`:

```text
1 2 3 4 6 12
```

### Multiples

Multiples are numbers obtained by multiplying a number by integers.

**Example:**

Positive multiples of `12`:

```text
12 24 36 48 60 ...
```

**Remember:**

- **Factor:** Divides the given number.
- **Multiple:** Is divisible by the given number.

---

## 7. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `void` | Indicates that a method does not return a value |
| `%` | Calculates the remainder after division |
| `==` | Compares two values |
| `<` | Checks whether the input is less than 1 |
| `if` | Performs input validation and checks factors |
| `for` | Iterates through candidate factors |
| `while` | Alternative loop for checking factors |
| `System.out.println()` | Prints a value followed by a new line |
| `return` | Exits the method when used in a `void` method |

---

## 8. Advanced Insight — Factor Pairs

Factors often appear in pairs.

For example, the factor pairs of `36` are:

| First Factor | Second Factor |
|---|---|
| 1 | 36 |
| 2 | 18 |
| 3 | 12 |
| 4 | 9 |
| 6 | 6 |

Notice that once we reach the square root of `36`, we have discovered all factor pairs.

This leads to an optimization:

Instead of checking every number from `1` to `number`, we can check candidates up to the square root of the number and identify both factors in each pair.

For example:

```text
36 / 2 = 18
```

If `2` is a factor of `36`, then `18` is also a factor.

**Important:** This is an advanced optimization. For the current Java Masterclass challenge, use the straightforward loop first. An optimized implementation must also avoid printing duplicate factors for perfect squares and may need additional logic to print factors in ascending order.

---

## 9. Important Notes

- The method must be named **`printFactors`**.
- It must accept exactly one parameter of type **`int`**, named `number`.
- It must be declared **`public static`**.
- Its return type should be **`void`** because it prints results rather than returning a value.
- If `number < 1`, print exactly **`"Invalid Value"`**.
- Zero and negative numbers are invalid.
- Use a `for` loop or `while` loop.
- Print only numbers that divide the input without leaving a remainder.
- The number `1` is a valid factor of every positive integer.
- The number itself is always a factor.
- Each factor can be printed on a separate line.
- Factors do not need to be separated by spaces.
- Do **not** add a `main` method to the solution code.

---

## 10. Key Concepts to Practice

1. Input validation.
2. Understanding factors and divisibility.
3. Using the remainder operator `%`.
4. Using `for` loops.
5. Using `while` loops.
6. Using conditional statements.
7. Avoiding division by zero.
8. Printing values using `System.out.println()`.
9. Understanding `void` methods.
10. Using `return` for early method termination.
11. Distinguishing factors from multiples.
12. Understanding factor pairs and basic algorithm optimization.

**Challenge Goal:** Implement `printFactors(int number)` independently using a loop, the remainder operator, conditional statements, and proper input validation.


## solution 

```java


public class FactorPrinter {
    // write code here
    
    public static void printFactors(int number) {
        
        if(number < 0) {
            System.out.println("Invalid Value");
            return; 
        }
        
        int temp = 1; 
    
        while (temp <= number) {
            
            if(number % temp == 0 )
                System.out.println(temp);
            
            temp++; 
        }
        
    }
}


```