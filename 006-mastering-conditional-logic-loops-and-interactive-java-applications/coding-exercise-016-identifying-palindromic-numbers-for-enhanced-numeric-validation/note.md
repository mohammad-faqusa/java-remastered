## Coding Exercise 016: Identifying Palindromic Numbers For Enhanced Numeric Validation


# Identifying Palindromic Numbers for Enhanced Numeric Validation

## Challenge Requirements

### 1. Create the `isPalindrome` Method

Write a method called **`isPalindrome`** with one **`int`** parameter named `number`.

The method must return a **`boolean`**:

- Return **`true`** if the number is a palindrome.
- Return **`false`** if the number is not a palindrome.
- Negative numbers can also be palindromes.

---

## 2. Example Input/Output

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `isPalindrome(-1221)` | `true` | The number is a palindrome. |
| `isPalindrome(707)` | `true` | Reversed: `707` |
| `isPalindrome(11212)` | `false` | Reversed: `21211`, which is not equal to `11212`. |

---

## 3. What Is a Palindrome Number?

A **palindrome number** is a number that remains the same when its digits are reversed.

**Examples:**

- `121` → Reversed: `121` → Palindrome
- `12321` → Reversed: `12321` → Palindrome
- `1001` → Reversed: `1001` → Palindrome
- `1234` → Reversed: `4321` → Not a palindrome

**Important:** Negative numbers can also be palindromes in this challenge. For example, `-1221` is considered a palindrome because its digits read the same forward and backward.

---

## 4. Logic to Check a Palindrome Number

Follow these steps:

1. Save the original number in a separate variable for comparison.
2. Reverse the digits of the given number.
3. Store the reversed number in a variable named `reverse`.
4. Compare the original number with the reversed number.
5. If both are equal, return `true`.
6. Otherwise, return `false`.

---

## 5. Logic to Reverse a Number

A **`while` loop** is recommended for this challenge.

### Step 1 — Initialize the Reverse Variable

Declare a variable to store the reversed number.

```java
int reverse = 0;
```

### Step 2 — Extract the Last Digit

Use the remainder operator (`%`) to extract the last digit.

```java
int lastDigit = number % 10;
```

**Example:**

```java
123 % 10; // 3
```

### Step 3 — Shift the Digits in `reverse`

Multiply `reverse` by 10 to shift its digits one place to the left.

```java
reverse = reverse * 10;
```

### Step 4 — Add the Last Digit

Add the extracted digit to `reverse`.

```java
reverse = reverse + lastDigit;
```

These two operations can also be combined:

```java
reverse = reverse * 10 + lastDigit;
```

### Step 5 — Remove the Last Digit

Use integer division by 10 to remove the last digit from `number`.

```java
number = number / 10;
```

**Example:**

```java
123 / 10; // 12
```

Because both operands are integers, Java discards the fractional part.

### Step 6 — Repeat the Process

Continue extracting and reversing digits until the remaining number becomes `0`.

For negative numbers, use a loop condition that also handles negative values, rather than checking only whether the number is positive.

---

## 6. Example: Reversing the Number `12321`

| Iteration | Current Number | Last Digit | Reverse |
|---|---:|---:|---:|
| Initial | 12321 | — | 0 |
| 1 | 12321 | 1 | 1 |
| 2 | 1232 | 2 | 12 |
| 3 | 123 | 3 | 123 |
| 4 | 12 | 2 | 1232 |
| 5 | 1 | 1 | 12321 |

After the final iteration:

- Original number: `12321`
- Reversed number: `12321`
- Result: `true`

---

## 7. Important Tips

### Tip 1 — Preserve the Original Number

The reversal process modifies the working number.

Therefore, preserve the original value in a separate variable so it can be compared with `reverse` after the loop.

### Tip 2 — Handle Negative Numbers

Negative numbers can also be palindromes in this exercise.

For example:

```java
isPalindrome(-1221); // true
```

**Java reminder:** Integer division truncates toward zero, and the remainder of a negative dividend can be negative.

Examples:

```java
-1221 % 10; // -1
-1221 / 10; // -122
```

### Tip 3 — Use a `while` Loop

A `while` loop is suitable because the reversal process continues until all digits have been processed.

### Tip 4 — Understand the Operators

| Operator | Purpose |
|---|---|
| `% 10` | Extracts the last digit |
| `* 10` | Shifts the reversed digits left |
| `/ 10` | Removes the last digit using integer division |
| `==` | Compares the original and reversed numbers |

### Tip 5 — Consider Integer Overflow

When reversing very large integers, multiplying `reverse` by 10 and adding a digit can exceed the range of Java's `int` type.

For advanced practice, consider how to detect or prevent integer overflow.

---

## 8. Important Notes

- The method must be named **`isPalindrome`**.
- It must accept exactly one **`int`** parameter named `number`.
- It must return a **`boolean`**.
- It must be declared **`public static`**.
- Negative numbers must be handled correctly.
- Preserve the original number for comparison.
- A `while` loop is recommended.
- Do not add a `main` method to the challenge solution.

---

## 9. Key Concepts to Practice

1. The remainder operator `%`.
2. Integer division `/`.
3. `while` loops.
4. Reversing integer digits.
5. Preserving original values.
6. Comparing integers using `==`.
7. Handling negative numbers.
8. Returning boolean values.
9. Understanding integer overflow.

**Challenge Goal:** Implement `isPalindrome(int number)` independently using arithmetic operations and a loop.

```java

public class NumberPalindrome {
    // write code here
    
    public static boolean isPalindrome(int number) {
        
        number = Math.abs(number); 
        
        int reverse = 0 ; 
        
        int temp = number; 
        
        while (temp > 0) {
            reverse *= 10; 
            reverse += temp % 10; 
            temp /= 10; 
        }
        
        if (reverse == number) {
            return true; 
        }
        
        return false; 
    }
}

```
