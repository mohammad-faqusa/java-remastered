## Coding Exercise 023: Confirming Perfect Numbers Through Sum Of Proper Divisors

# Confirming Perfect Numbers Through the Sum of Proper Divisors

## 1. Challenge Requirements

Write a method named **`isPerfectNumber`** with one parameter:

- **`number`** — An integer (`int`) representing the number to check.

The method must:

1. Accept one integer parameter named `number`.
2. Check whether `number` is less than `1`.
3. Return **`false`** if `number < 1`.
4. Find all **proper positive divisors** of the number.
5. Calculate the sum of those divisors.
6. Compare the sum with the original number.
7. Return **`true`** if the sum equals the original number.
8. Otherwise, return **`false`**.
9. Use a **`for` loop** or **`while` loop** to find the divisors.

---

## 2. Example Input/Output

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `isPerfectNumber(6)` | `true` | 1 + 2 + 3 = 6 |
| `isPerfectNumber(28)` | `true` | 1 + 2 + 4 + 7 + 14 = 28 |
| `isPerfectNumber(5)` | `false` | Its only proper positive divisor is 1. |
| `isPerfectNumber(-1)` | `false` | The number is less than 1. |

### Additional Examples

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `isPerfectNumber(1)` | `false` | It has no proper positive divisors. |
| `isPerfectNumber(0)` | `false` | Invalid input |
| `isPerfectNumber(12)` | `false` | 1 + 2 + 3 + 4 + 6 = 16, not 12 |
| `isPerfectNumber(496)` | `true` | Its proper divisors sum to 496. |
| `isPerfectNumber(8128)` | `true` | Its proper divisors sum to 8128. |
| `isPerfectNumber(10)` | `false` | 1 + 2 + 5 = 8, not 10 |

---

## 3. What Is a Perfect Number?

A **perfect number** is a positive integer that is equal to the sum of its **proper positive divisors**.

A **proper positive divisor** is a positive integer that divides a given number exactly, without leaving a remainder, excluding the number itself.

### Example 1 — Perfect Number: 6

The positive divisors of `6` are:

`1, 2, 3, 6`

However, proper divisors **exclude the number itself**.

Therefore, the proper divisors are:

`1, 2, 3`

Their sum is:

```text
1 + 2 + 3 = 6
```

Since the sum equals the original number:

**6 is a perfect number.**

It is also the smallest positive perfect number.

### Example 2 — Perfect Number: 28

The positive divisors of `28` are:

`1, 2, 4, 7, 14, 28`

Exclude `28` itself.

Proper divisors:

`1, 2, 4, 7, 14`

Calculate their sum:

```text
1 + 2 + 4 + 7 + 14 = 28
```

Therefore:

**28 is a perfect number.**

### Example 3 — Not a Perfect Number: 5

The positive divisors of `5` are:

`1, 5`

Exclude the number itself.

Proper divisor:

`1`

Sum:

```text
1 != 5
```

Therefore:

**5 is not a perfect number.**

---

## 4. Understanding Proper Divisors vs. All Divisors

This distinction is essential for solving the challenge correctly.

| Number | All Positive Divisors | Proper Positive Divisors |
|---|---|---|
| 6 | 1, 2, 3, 6 | 1, 2, 3 |
| 10 | 1, 2, 5, 10 | 1, 2, 5 |
| 12 | 1, 2, 3, 4, 6, 12 | 1, 2, 3, 4, 6 |
| 28 | 1, 2, 4, 7, 14, 28 | 1, 2, 4, 7, 14 |

**Important:** The original number must never be included when calculating the sum of proper divisors.

---

## 5. Tips for Solving the Challenge

### Tip 1 — Validate the Input

Before checking whether the number is perfect, verify that it is positive.

If the number is less than `1`, return `false`.

Examples:

```java
number < 1
```

This condition rejects both zero and negative numbers.

### Tip 2 — Initialize a Sum Variable

Declare an integer variable to store the sum of proper divisors.

```java
int sum = 0;
```

Whenever a valid proper divisor is found, add it to the sum.

### Tip 3 — Use the Remainder Operator `%`

The remainder operator determines whether a number is divisible by another integer.

A candidate is a divisor when:

```java
number % divisor == 0
```

**Examples:**

```java
6 % 2 == 0;   // true
6 % 4 == 0;   // false

28 % 7 == 0;  // true
28 % 5 == 0;  // false
```

If the remainder is `0`, the candidate divides the number exactly.

### Tip 4 — Use a Loop

Use a `for` loop or `while` loop to examine possible proper divisors.

The loop should:

1. Start checking from `1`.
2. Examine positive integers smaller than `number`.
3. Determine whether each candidate divides `number` without a remainder.
4. Add qualifying divisors to `sum`.
5. Stop once all possible proper divisors have been checked.

**Important:** The loop must not include `number` itself because proper divisors exclude the original number.

### Tip 5 — Compare the Sum with the Original Number

After the loop finishes, compare the accumulated sum with `number`.

The number is perfect if:

```java
sum == number
```

If the comparison evaluates to `true`, the number is perfect.

Otherwise, it is not.

---

## 6. Step-by-Step Example

Consider:

**`isPerfectNumber(28)`**

### Step 1 — Validate the Number

```text
number = 28

28 >= 1 → Valid
```

### Step 2 — Initialize the Sum

```text
sum = 0
```

### Step 3 — Check Possible Proper Divisors

The loop examines candidates from `1` to `27`.

| Candidate | `28 % candidate` | Proper Divisor? | Running Sum |
|---|---:|---|---:|
| 1 | 0 | Yes | 1 |
| 2 | 0 | Yes | 3 |
| 3 | 1 | No | 3 |
| 4 | 0 | Yes | 7 |
| 5 | 3 | No | 7 |
| 6 | 4 | No | 7 |
| 7 | 0 | Yes | 14 |
| 8–13 | Nonzero | No | 14 |
| 14 | 0 | Yes | 28 |
| 15–27 | Nonzero | No | 28 |

### Step 4 — Compare the Sum

```text
sum    = 28
number = 28
```

The values are equal.

**Expected result: `true`**

---

## 7. Special Cases

### Case 1 — Number Equals 1

Consider:

```java
isPerfectNumber(1);
```

The number `1` has no proper positive divisors.

Therefore:

```text
sum = 0
number = 1

0 != 1
```

**Expected result: `false`**

Although `1` is positive, it is not a perfect number.

### Case 2 — Prime Numbers

A **prime number** is a positive integer greater than `1` that has exactly two positive divisors: `1` and itself.

Examples:

`2, 3, 5, 7, 11, 13`

Since a prime number has only one proper positive divisor, which is `1`, it cannot be perfect.

For example:

```text
Number: 7

Proper divisors: 1

Sum = 1

1 != 7
```

Therefore:

**7 is not a perfect number.**

### Case 3 — Number 12

The proper divisors of `12` are:

`1, 2, 3, 4, 6`

Their sum is:

```text
1 + 2 + 3 + 4 + 6 = 16
```

Since:

```text
16 != 12
```

**12 is not a perfect number.**

Notice that the sum of its proper divisors is greater than the number itself.

---

## 8. Advanced Insight — Classification of Numbers

Positive integers can be classified according to the sum of their proper positive divisors.

| Classification | Condition | Example |
|---|---|---|
| Deficient Number | Sum of proper divisors < number | 10 → sum = 8 |
| Perfect Number | Sum of proper divisors = number | 28 → sum = 28 |
| Abundant Number | Sum of proper divisors > number | 12 → sum = 16 |

### Deficient Number

A **deficient number** has a sum of proper positive divisors smaller than itself.

Example:

```text
Number: 10

Proper divisors: 1, 2, 5

Sum = 8

8 < 10
```

Therefore, `10` is deficient.

### Perfect Number

A perfect number has a sum of proper positive divisors equal to itself.

Example:

```text
Number: 6

Proper divisors: 1, 2, 3

Sum = 6
```

Therefore, `6` is perfect.

### Abundant Number

An **abundant number** has a sum of proper positive divisors greater than itself.

Example:

```text
Number: 12

Proper divisors: 1, 2, 3, 4, 6

Sum = 16

16 > 12
```

Therefore, `12` is abundant.

**Important:** This classification is additional mathematical knowledge. The challenge only requires identifying perfect numbers.

---

## 9. Advanced Optimization — Factor Pairs

The straightforward algorithm checks potential divisors individually.

However, factors appear in pairs.

For example, the factor pairs of `28` are:

| First Factor | Second Factor |
|---|---|
| 1 | 28 |
| 2 | 14 |
| 4 | 7 |

This means an optimized algorithm can check potential divisors only up to the square root of the number.

When a divisor is found, its paired divisor can also be determined.

### Important Considerations

- Exclude the original number itself.
- Avoid counting the same divisor twice when the number is a perfect square.
- Handle `1` separately.
- Be careful with integer overflow when calculating sums or loop boundaries.

### Time Complexity

| Approach | Time Complexity |
|---|---|
| Check all integers below the number | O(n) |
| Use factor pairs up to the square root | O(√n) |

The optimized approach can substantially reduce the number of iterations for large inputs.

**For your current Java Masterclass exercise, start with the straightforward loop.** Practice the optimized version after you understand the original algorithm.

---

## 10. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `boolean` | Represents `true` or `false` |
| `%` | Checks divisibility |
| `==` | Compares the sum with the original number |
| `<` | Validates input and controls the loop range |
| `if` | Performs conditional checks |
| `for` | Iterates through possible divisors |
| `while` | Alternative loop for checking divisors |
| `sum += divisor` | Accumulates valid proper divisors |
| `return` | Returns the boolean result and exits the method |

---

## 11. Important Notes

- The method must be named **`isPerfectNumber`**.
- It must accept exactly one parameter of type **`int`**, named `number`.
- It must return a **`boolean`**.
- It must be declared **`public static`**.
- If `number < 1`, return **`false`**.
- The number `1` is valid input but is **not** a perfect number.
- Proper divisors must be positive integers.
- Proper divisors must divide the number without leaving a remainder.
- Proper divisors must exclude the number itself.
- Use a `for` loop or `while` loop.
- Use the remainder operator `%` to check divisibility.
- Accumulate the sum of proper divisors.
- Return `true` only when the sum equals the original number.
- Return `false` otherwise.
- Do **not** add a `main` method to the solution code.

---

## 12. Key Concepts to Practice

1. Understanding perfect numbers.
2. Distinguishing proper divisors from all divisors.
3. Input validation.
4. Checking divisibility using `%`.
5. Using `for` loops.
6. Using `while` loops.
7. Accumulating values using `+=`.
8. Comparing integers using `==`.
9. Returning boolean values.
10. Handling special cases such as `1`, `0`, and negative numbers.
11. Understanding prime numbers.
12. Distinguishing deficient, perfect, and abundant numbers.
13. Understanding factor pairs.
14. Comparing O(n) and O(√n) algorithms.

**Challenge Goal:** Implement `isPerfectNumber(int number)` independently using input validation, loops, the remainder operator, and accumulation. After completing the basic solution, try optimizing it using factor pairs.


## solution 

```java

public class PerfectNumber {
    // write code here
    
    public static boolean isPerfectNumber(int number) {
        
        if(number < 1) return false; 
        
        
        int sumOfFactors = 0; 
        
        int factor = 0; 
        
        while(factor < number) {
            factor++;
            if(factor == number) break; 
            if(number % factor != 0) continue; 
            
            sumOfFactors+= factor;
            
        }
        
        if (number == sumOfFactors) return true; 
        
        return false; 
    }
}
```