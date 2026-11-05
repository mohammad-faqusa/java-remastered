## Coding Exercise 022: Deriving The Greatest Common Divisor (GCD) Efficiently
# Deriving the Greatest Common Divisor (GCD) Efficiently

## 1. Challenge Requirements

Write a method named **`getGreatestCommonDivisor`** with two parameters of type **`int`**:

- **`first`** — The first integer.
- **`second`** — The second integer.

The method must:

1. Accept two integer parameters named `first` and `second`.
2. Check whether either parameter is less than `10`.
3. Return **`-1`** if either parameter is less than `10`, indicating invalid input.
4. Find the **Greatest Common Divisor (GCD)** of the two numbers.
5. Return the GCD as an **`int`**.
6. Use a **`for` loop** or **`while` loop** to determine the GCD.

---

## 2. Example Input/Output

| Method Call | Expected Return Value | Explanation |
|---|---:|---|
| `getGreatestCommonDivisor(25, 15)` | `5` | Both numbers are divisible by 5. |
| `getGreatestCommonDivisor(12, 30)` | `6` | Both numbers are divisible by 6. |
| `getGreatestCommonDivisor(9, 18)` | `-1` | The first parameter is less than 10. |
| `getGreatestCommonDivisor(81, 153)` | `9` | The greatest common divisor is 9. |

### Additional Examples

| Method Call | Expected Return Value | Explanation |
|---|---:|---|
| `getGreatestCommonDivisor(10, 10)` | `10` | Both numbers are equal. |
| `getGreatestCommonDivisor(10, 20)` | `10` | 10 divides both numbers. |
| `getGreatestCommonDivisor(17, 19)` | `1` | The numbers have no common factor greater than 1. |
| `getGreatestCommonDivisor(24, 36)` | `12` | 12 is the largest common divisor. |
| `getGreatestCommonDivisor(100, 250)` | `50` | Both numbers are divisible by 50. |
| `getGreatestCommonDivisor(10, 9)` | `-1` | The second parameter is less than 10. |

---

## 3. Understanding the Greatest Common Divisor (GCD)

The **Greatest Common Divisor (GCD)** is the largest positive integer that divides two integers exactly, without leaving a remainder.

It is also called the **Greatest Common Factor (GCF)** or **Highest Common Factor (HCF)**.

### Example — GCD of 12 and 30

**Factors of 12:**

`1, 2, 3, 4, 6, 12`

**Factors of 30:**

`1, 2, 3, 5, 6, 10, 15, 30`

**Common factors:**

`1, 2, 3, 6`

The largest common factor is **6**.

Therefore:

```text
GCD(12, 30) = 6
```

**Important:** Every pair of positive integers has a GCD of at least `1`.

---

## 4. Tips for Solving the Challenge

### Tip 1 — Validate Both Parameters

Before calculating the GCD, check whether either parameter is less than `10`.

If either value is invalid, return `-1` immediately.

**Remember:** Both parameters must be greater than or equal to `10`.

### Tip 2 — Find the Smaller Number

The GCD cannot be greater than the smaller of the two positive numbers.

For example:

```text
first  = 12
second = 30

Minimum = 12
```

You only need to check possible common divisors up to `12`.

Java provides the `Math.min()` method:

```java
int min = Math.min(first, second);
```

This returns the smaller of the two values.

### Tip 3 — Use the Remainder Operator `%`

A number is a common divisor when it divides **both numbers** without leaving a remainder.

The condition is:

```java
first % divisor == 0 && second % divisor == 0
```

Both expressions must be true.

**Examples:**

```java
12 % 6 == 0;  // true
30 % 6 == 0;  // true

12 % 5 == 0;  // false
30 % 5 == 0;  // true
```

Since `5` does not divide both numbers, it is not a common divisor of `12` and `30`.

### Tip 4 — Use a Loop

Use a `for` loop or `while` loop to test possible divisors.

A straightforward approach:

1. Start checking from `1`.
2. Continue up to the smaller number.
3. Check whether the candidate divides both numbers.
4. Keep track of the largest valid common divisor.
5. Return the final GCD.

### Tip 5 — Understand the Logical AND Operator

Use `&&` because **both numbers must be divisible by the same candidate**.

```java
first % divisor == 0 && second % divisor == 0
```

If either remainder is not `0`, the candidate is not a common divisor.

---

## 5. Step-by-Step Example

Consider:

**`getGreatestCommonDivisor(12, 30)`**

### Step 1 — Validate the Inputs

```text
first  = 12 → Valid
second = 30 → Valid
```

Both values are greater than or equal to `10`.

### Step 2 — Find the Minimum

```text
Minimum = 12
```

Therefore, check candidate divisors from `1` to `12`.

### Step 3 — Check Common Divisors

| Divisor | `12 % divisor` | `30 % divisor` | Common Divisor? |
|---|---:|---:|---|
| 1 | 0 | 0 | Yes |
| 2 | 0 | 0 | Yes |
| 3 | 0 | 0 | Yes |
| 4 | 0 | 2 | No |
| 5 | 2 | 0 | No |
| 6 | 0 | 0 | Yes |
| 7 | 5 | 2 | No |
| 8 | 4 | 6 | No |
| 9 | 3 | 3 | No |
| 10 | 2 | 0 | No |
| 11 | 1 | 8 | No |
| 12 | 0 | 6 | No |

### Step 4 — Determine the Greatest Common Divisor

The common divisors are:

```text
1, 2, 3, 6
```

The largest is `6`.

**Expected result: `6`**

---

## 6. Alternative Approach — Search Backward

Instead of checking possible divisors from `1` upward, you can start from the smaller number and work backward.

### How It Works

1. Find the minimum of the two numbers.
2. Start checking possible divisors from that minimum.
3. Decrease the candidate divisor by `1` each iteration.
4. Check whether it divides both numbers.
5. Return the first common divisor found.

### Example

For `12` and `30`:

```text
12 → Not common
11 → Not common
10 → Not common
 9 → Not common
 8 → Not common
 7 → Not common
 6 → Common divisor!
```

Because the search proceeds from largest to smallest, the **first common divisor found is automatically the GCD**.

This avoids checking smaller divisors after the answer has been found.

---

## 7. Advanced Insight — Euclidean Algorithm

The **Euclidean Algorithm** is a more efficient method for calculating the GCD, particularly for large integers.

It is based on the mathematical property:

```text
GCD(a, b) = GCD(b, a % b)
```

The process continues until the remainder becomes `0`.

### Example — GCD of 81 and 153

```text
153 % 81 = 72
81 % 72  = 9
72 % 9   = 0
```

When the remainder becomes `0`, the last nonzero divisor is the GCD.

Therefore:

```text
GCD(81, 153) = 9
```

### Why Is This Algorithm Better?

The straightforward approach may check many possible divisors.

The Euclidean Algorithm repeatedly reduces the problem using remainders and generally requires far fewer iterations.

| Algorithm | Time Complexity |
|---|---|
| Check every candidate up to the minimum | O(min(a, b)) |
| Search backward from the minimum | O(min(a, b)) worst case |
| Euclidean Algorithm | O(log(min(a, b))) |

These complexities assume positive integer inputs and constant-time arithmetic operations.

**Important:** For your current Java Masterclass challenge, practice the straightforward loop first. Once you understand it completely, try implementing the Euclidean Algorithm as an additional exercise.

---

## 8. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `%` | Calculates the remainder after integer division |
| `&&` | Checks whether both divisibility conditions are true |
| `<` | Checks whether a parameter is less than 10 |
| `==` | Compares integer values |
| `Math.min()` | Returns the smaller of two values |
| `for` | Iterates through possible divisors |
| `while` | Alternative loop for finding the GCD |
| `return` | Returns the GCD or invalid-input result |
| `break` | Terminates a loop early when appropriate |

---

## 9. Important Notes

- The method must be named **`getGreatestCommonDivisor`**.
- It must accept exactly two parameters of type **`int`**, named `first` and `second`.
- It must return an **`int`**.
- It must be declared **`public static`**.
- Both parameters must be greater than or equal to `10`.
- If either parameter is less than `10`, return **`-1`**.
- The GCD must divide both numbers without leaving a remainder.
- The GCD cannot exceed the smaller of the two positive numbers.
- Use a `for` loop or `while` loop.
- The remainder operator `%` is essential for checking divisibility.
- `Math.min()` can be used to determine the smaller input.
- If the numbers are equal and valid, their GCD is that number.
- If two numbers have no common divisor greater than `1`, their GCD is `1`.
- Do **not** add a `main` method to the solution code.

---

## 10. Key Concepts to Practice

1. Input validation.
2. Understanding factors and common divisors.
3. Calculating the Greatest Common Divisor.
4. Using the remainder operator `%`.
5. Using logical AND (`&&`).
6. Finding the smaller number with `Math.min()`.
7. Using `for` loops.
8. Using `while` loops.
9. Tracking the greatest valid divisor.
10. Searching forward versus backward.
11. Using early returns.
12. Understanding the Euclidean Algorithm.
13. Comparing basic algorithm time complexities.
14. Handling equal numbers and relatively prime numbers.

**Challenge Goal:** Implement `getGreatestCommonDivisor(int first, int second)` independently using input validation, loops, arithmetic operations, and logical comparisons. After completing the basic solution, try implementing the more efficient Euclidean Algorithm.

## solution 

```java

public class GreatestCommonDivisor {
    // write code here
    
    public static int getGreatestCommonDivisor(int first, int second) {
        
        if(first < 10 || second < 10) return -1; 
        
        int max = Math.max(first, second); 
        int min = Math.min(first, second); 
        
        int minCountDiv = 1; 
        
        while(min / minCountDiv > 0) {
            
            int maxCountDiv = 1; 
            
            while (max / maxCountDiv >= min / minCountDiv) {
                if(max / maxCountDiv == min / minCountDiv) 
                    return min / minCountDiv; 
                    
                maxCountDiv++; 
                while(max % maxCountDiv != 0) {
                    maxCountDiv++; 
                } 
            
            }
            
            minCountDiv++; 
            while(min % minCountDiv != 0) {
                    minCountDiv++; 
            }
            
        }
            return -1; 

    }
    
}


```