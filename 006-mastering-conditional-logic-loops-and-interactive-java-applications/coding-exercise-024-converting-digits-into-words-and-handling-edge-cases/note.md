## Coding Exercise 024: Converting Digits Into Words And Handling Edge Cases


# Converting Digits into Words and Handling Edge Cases

## 1. Challenge Requirements

Write **three `public static` methods**:

1. `numberToWords(int number)`
2. `reverse(int number)`
3. `getDigitCount(int number)`

The main objective is to convert each digit of a given integer into its corresponding English word while preserving the original digit order and handling special cases such as negative numbers, zero, and trailing zeros.

---

## 2. Method 1 — `numberToWords`

### Requirements

Write a method named **`numberToWords`** with one parameter:

- **`number`** — An integer (`int`) whose digits must be printed as words.

The method must:

1. Accept one integer parameter.
2. Print **`"Invalid Value"`** if `number` is negative.
3. Convert each digit into its corresponding English word.
4. Print the words in the same order as the digits in the original number.
5. Use the **`reverse`** method to reverse the number before extracting digits.
6. Use the **`getDigitCount`** method to handle zeros lost during reversal.
7. Print every digit, including zeros.
8. Return no value (`void`).

### Digit-to-Word Mapping

| Digit | Word |
|---|---|
| 0 | Zero |
| 1 | One |
| 2 | Two |
| 3 | Three |
| 4 | Four |
| 5 | Five |
| 6 | Six |
| 7 | Seven |
| 8 | Eight |
| 9 | Nine |

### Example Input/Output

| Method Call | Expected Output |
|---|---|
| `numberToWords(123)` | One Two Three |
| `numberToWords(1010)` | One Zero One Zero |
| `numberToWords(1000)` | One Zero Zero Zero |
| `numberToWords(-12)` | Invalid Value |

### Additional Examples

| Method Call | Expected Output |
|---|---|
| `numberToWords(0)` | Zero |
| `numberToWords(5)` | Five |
| `numberToWords(100)` | One Zero Zero |
| `numberToWords(105)` | One Zero Five |
| `numberToWords(2002)` | Two Zero Zero Two |
| `numberToWords(1200)` | One Two Zero Zero |

**Important:** The method must print each digit separately. It must not convert the number into its ordinary spoken form.

For example, `123` becomes **"One Two Three"**, not "One Hundred Twenty-Three".

---

## 3. Understanding the Digit Extraction Problem

The remainder operator `%` extracts the last digit of a positive integer.

```java
int lastDigit = number % 10;
```

### Example

```java
234 % 10; // 4
```

After extracting the last digit, integer division removes it:

```java
number = number / 10;
```

Example:

```text
234 / 10 = 23
23 / 10  = 2
2 / 10   = 0
```

### The Problem

If the original number is `234`, extracting digits using `% 10` produces:

```text
4 → 3 → 2
```

Printing the corresponding words directly would produce:

```text
Four Three Two
```

This is incorrect because the expected output is:

```text
Two Three Four
```

### The Solution

Reverse the number first.

```text
Original number: 234
Reversed number: 432
```

Then extract the digits of `432`:

```text
432 % 10 = 2
43 % 10  = 3
4 % 10   = 4
```

The words are now produced in the correct order:

```text
Two Three Four
```

---

## 4. Method 2 — `reverse`

### Requirements

Write a method named **`reverse`** with one parameter of type **`int`**.

The method must:

1. Accept an integer parameter.
2. Reverse the order of its digits.
3. Preserve the sign of negative numbers.
4. Return the reversed integer.
5. Handle numbers ending in zero.

### Example Input/Output

| Method Call | Expected Return Value |
|---|---:|
| `reverse(-121)` | -121 |
| `reverse(1212)` | 2121 |
| `reverse(1234)` | 4321 |
| `reverse(100)` | 1 |

### Additional Examples

| Method Call | Expected Return Value |
|---|---:|
| `reverse(0)` | 0 |
| `reverse(456)` | 654 |
| `reverse(1200)` | 21 |
| `reverse(-123)` | -321 |
| `reverse(1010)` | 101 |

---

## 5. Logic for Reversing an Integer

### Step 1 — Initialize the Reversed Number

Create a variable to store the result.

```java
int reversed = 0;
```

### Step 2 — Extract the Last Digit

Use the remainder operator:

```java
int lastDigit = number % 10;
```

### Step 3 — Shift the Reversed Number

Multiply the current reversed value by `10`:

```java
reversed = reversed * 10;
```

This shifts its digits one decimal place to the left.

### Step 4 — Append the Extracted Digit

Add the extracted digit:

```java
reversed = reversed + lastDigit;
```

These operations can be combined:

```java
reversed = reversed * 10 + lastDigit;
```

### Step 5 — Remove the Processed Digit

Use integer division:

```java
number = number / 10;
```

### Step 6 — Repeat

Continue until the working number becomes `0`.

A **`while` loop** is appropriate.

**Important:** Negative numbers must also be processed. In Java, integer division truncates toward zero, so repeatedly dividing a negative integer by `10` eventually produces `0`.

Examples:

```java
-123 % 10; // -3
-123 / 10; // -12
```

---

## 6. Step-by-Step Example — Reversing `1234`

| Iteration | Current Number | Last Digit | Reversed Number |
|---|---:|---:|---:|
| Initial | 1234 | — | 0 |
| 1 | 1234 | 4 | 4 |
| 2 | 123 | 3 | 43 |
| 3 | 12 | 2 | 432 |
| 4 | 1 | 1 | 4321 |

After all digits have been processed:

```text
Original: 1234
Reversed: 4321
```

**Expected result: `4321`**

### Why Does `reverse(100)` Return `1`?

Consider:

```text
Original: 100

Mathematical reversal: 001
```

An integer cannot preserve leading zeros.

Therefore:

```text
001 = 1
```

This creates an important problem when converting numbers into words.

For example:

```text
Original: 100
Reversed: 1
```

Without additional logic, `numberToWords(100)` would print only:

```text
One
```

But the expected output is:

```text
One Zero Zero
```

This is why the third method, **`getDigitCount`**, is necessary.

---

## 7. Method 3 — `getDigitCount`

### Requirements

Write a method named **`getDigitCount`** with one parameter:

- **`number`** — An integer (`int`) whose digits must be counted.

The method must:

1. Accept one integer parameter.
2. Return **`-1`** if the number is negative.
3. Count the digits of a nonnegative integer.
4. Return the number of digits.
5. Treat `0` as a number containing exactly **one digit**.

### Example Input/Output

| Method Call | Expected Return Value |
|---|---:|
| `getDigitCount(0)` | 1 |
| `getDigitCount(123)` | 3 |
| `getDigitCount(-12)` | -1 |
| `getDigitCount(5200)` | 4 |

### Additional Examples

| Method Call | Expected Return Value |
|---|---:|
| `getDigitCount(5)` | 1 |
| `getDigitCount(10)` | 2 |
| `getDigitCount(100)` | 3 |
| `getDigitCount(1000)` | 4 |
| `getDigitCount(98765)` | 5 |

---

## 8. Logic for Counting Digits

### Step 1 — Validate the Input

Check whether the number is negative.

If it is negative, return `-1`.

### Step 2 — Handle Zero

Zero contains exactly one digit.

```text
Number: 0
Digit count: 1
```

**Important:** A loop that executes only while `number > 0` will not process zero unless this special case is handled.

### Step 3 — Initialize a Counter

Create a variable to count the digits.

```java
int count = 0;
```

### Step 4 — Remove Digits Repeatedly

Divide the number by `10` using integer division.

```java
number = number / 10;
```

Increase the counter each time a digit is removed.

### Step 5 — Return the Counter

When the number becomes `0`, return the total digit count.

### Example — Counting Digits in `5200`

| Iteration | Current Number | Number After Division | Count |
|---|---:|---:|---:|
| 1 | 5200 | 520 | 1 |
| 2 | 520 | 52 | 2 |
| 3 | 52 | 5 | 3 |
| 4 | 5 | 0 | 4 |

**Expected result: `4`**

---

## 9. Handling Trailing Zeros Correctly

This is the most important edge case in the challenge.

### Example — `numberToWords(1000)`

The original number contains four digits:

```text
1 0 0 0
```

After reversal:

```text
1000 → 0001
```

However, an integer cannot store leading zeros.

Therefore:

```java
reverse(1000); // 1
```

If we print the digits of the reversed number, we obtain:

```text
One
```

But the correct output is:

```text
One Zero Zero Zero
```

### Solution — Compare Digit Counts

Calculate:

```text
Original digit count = 4
Reversed digit count = 1

Missing zeros = 4 - 1 = 3
```

After printing the digits of the reversed number, print **three additional occurrences of "Zero"**.

A `for` loop can be used for this purpose.

### More Examples

| Original Number | Reversed Number | Original Digits | Reversed Digits | Missing Zeros |
|---|---:|---:|---:|---:|
| 100 | 1 | 3 | 1 | 2 |
| 1010 | 101 | 4 | 3 | 1 |
| 1200 | 21 | 4 | 2 | 2 |
| 123 | 321 | 3 | 3 | 0 |
| 2002 | 2002 | 4 | 4 | 0 |

**Important:** The missing zeros must be printed **after** processing the reversed number, because they correspond to trailing zeros in the original number.

---

## 10. Complete Execution Example — `numberToWords(1010)`

### Step 1 — Validate the Number

```text
number = 1010

1010 >= 0 → Valid
```

### Step 2 — Count the Original Digits

```text
getDigitCount(1010) = 4
```

### Step 3 — Reverse the Number

```text
reverse(1010) = 101
```

### Step 4 — Process the Reversed Number

| Iteration | Current Reversed Number | Extracted Digit | Printed Word |
|---|---:|---:|---|
| 1 | 101 | 1 | One |
| 2 | 10 | 0 | Zero |
| 3 | 1 | 1 | One |

Current output:

```text
One Zero One
```

### Step 5 — Calculate Missing Zeros

```text
Original digit count = 4
Reversed digit count = 3

Missing zeros = 4 - 3 = 1
```

### Step 6 — Print the Missing Zero

Print one additional `"Zero"`.

### Final Output

```text
One Zero One Zero
```

---

## 11. Special Cases and Edge Cases

### Case 1 — Negative Number

```java
numberToWords(-12);
```

Expected output:

```text
Invalid Value
```

However:

```java
reverse(-121);
```

must still return:

```text
-121
```

**Remember:** `numberToWords` rejects negative numbers, but `reverse` must support them.

### Case 2 — Zero

```java
numberToWords(0);
```

Expected output:

```text
Zero
```

Also:

```java
getDigitCount(0); // 1
reverse(0);       // 0
```

Zero requires special attention because a conventional `while (number != 0)` loop executes zero times when its initial value is `0`.

### Case 3 — Single-Digit Number

```java
numberToWords(7);
```

Expected output:

```text
Seven
```

No additional zeros are required.

### Case 4 — Number Ending in Zeros

```java
numberToWords(5000);
```

Expected output:

```text
Five Zero Zero Zero
```

The original digit count must be preserved to restore the missing zeros.

### Case 5 — Number Containing Internal Zeros

```java
numberToWords(2002);
```

Expected output:

```text
Two Zero Zero Two
```

Internal zeros must be printed during normal digit processing.

Only zeros lost during reversal require additional printing.

### Case 6 — Integer Overflow

Java's `int` type has a fixed range:

```text
-2,147,483,648 to 2,147,483,647
```

Reversing certain integers can produce a value outside this range.

For example, the mathematical reversal of `1,534,236,469` is `9,646,324,351`, which exceeds the maximum `int` value.

In Java, ordinary `int` arithmetic can overflow and produce an incorrect result.

**Advanced insight:** A production-quality reversal algorithm should detect overflow or use a wider type when appropriate. The challenge specifies an `int` return value, so not every mathematical reversal can be represented.

---

## 12. Understanding the `switch` Statement

A **`switch` statement** is useful for converting an extracted digit into its corresponding word.

The extracted digit can only be one of the following:

```text
0 1 2 3 4 5 6 7 8 9
```

Each value corresponds to a specific word.

For example:

```text
0 → Zero
1 → One
2 → Two
...
9 → Nine
```

A `switch` statement can select the appropriate word based on the digit's value.

This is often clearer than writing ten separate `if` statements.

### Important Concepts

- A `case` represents a possible value.
- A traditional `break` exits the `switch` after a matching case.
- A `default` branch can handle unexpected values.
- A Java `switch` statement can be placed inside a loop.

**Reminder:** `break` inside a traditional `switch` exits that switch, not an enclosing loop.

---

## 13. Choosing the Correct Loop

Different parts of this challenge benefit from different loops.

| Operation | Recommended Loop | Reason |
|---|---|---|
| Reverse an integer | `while` | Continue until all digits are processed |
| Count digits | `while` | Divide until the number becomes zero |
| Print digit words | `while` or `do-while` | Extract and process digits |
| Print missing zeros | `for` | Repeat a known number of times |

### `while` vs. `do-while`

A `while` loop checks its condition before executing.

A `do-while` loop executes its body at least once.

For processing the number `0`, a `do-while` loop can be useful because the digit `0` must still be processed and printed as `"Zero"`.

---

## 14. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `void` | Indicates that a method returns no value |
| `% 10` | Extracts the last digit |
| `/ 10` | Removes the last digit |
| `* 10` | Shifts digits left when building a reversed number |
| `while` | Repeats digit-processing operations |
| `do-while` | Executes at least once |
| `for` | Repeats a known number of operations |
| `switch` | Converts digit values into words |
| `if` | Handles validation and special cases |
| `return` | Exits a method or returns a value |
| `System.out.println()` | Prints text followed by a new line |

---

## 15. Important Notes

- Write exactly **three methods**.
- All methods must be declared **`public static`**.
- `numberToWords` must accept one `int` parameter named `number`.
- `numberToWords` must return `void`.
- `reverse` must accept one `int` parameter and return an `int`.
- `getDigitCount` must accept one `int` parameter named `number` and return an `int`.
- `numberToWords` must print `"Invalid Value"` for negative inputs.
- `getDigitCount` must return `-1` for negative inputs.
- `getDigitCount(0)` must return `1`.
- `reverse` must support negative integers.
- `numberToWords` must call `reverse`.
- `numberToWords` must use `getDigitCount` to handle lost zeros.
- Digits must be printed in their original order.
- Internal zeros must be preserved.
- Trailing zeros must also be printed.
- Each word may appear on a separate line.
- Do **not** add a `main` method to the solution code.

---

## 16. Key Concepts to Practice

1. Extracting digits with `% 10`.
2. Removing digits with integer division.
3. Reversing integers.
4. Counting digits.
5. Understanding leading and trailing zeros.
6. Using `while` loops.
7. Using `do-while` loops.
8. Using `for` loops.
9. Using `switch` statements.
10. Calling methods from other methods.
11. Handling invalid input.
12. Handling negative numbers.
13. Handling zero correctly.
14. Preserving the original digit count.
15. Understanding Java integer overflow.
16. Separating a complex problem into smaller reusable methods.

---

## 17. Challenge Completion Checklist

- [ ] Implement `reverse(int number)`.
- [ ] Verify reversal works for positive numbers.
- [ ] Verify reversal works for negative numbers.
- [ ] Implement `getDigitCount(int number)`.
- [ ] Verify digit counting works for zero.
- [ ] Verify negative values return `-1`.
- [ ] Implement `numberToWords(int number)`.
- [ ] Convert each extracted digit into a word.
- [ ] Print words in the correct order.
- [ ] Handle internal zeros.
- [ ] Restore zeros lost during reversal.
- [ ] Test all provided examples.
- [ ] Ensure all three methods are `public static`.
- [ ] Do not add a `main` method.

**Challenge Goal:** Implement `numberToWords(int number)`, `reverse(int number)`, and `getDigitCount(int number)` independently using loops, arithmetic operations, conditional logic, and reusable methods.

**Main lesson:** Reversing a number solves the digit-order problem, while counting the original digits solves the lost-zero problem. Together, these techniques allow the program to print every digit correctly, including special cases.


## solution 

```java

public class NumberToWords {
    // write code here
    
    public static void numberToWords(int number) {
        
        if(number < 0) {
            System.out.println("Invalid Value");
            return; 
        }; 
        
        int nDigits = getDigitCount(number); 

        int reverse = reverse(number); 
        
        while(reverse > 0) {
            
            
            String word = switch(reverse % 10) {
                case 0 -> "Zero"; 
                case 1 -> "One"; 
                case 2 -> "Two"; 
                case 3 -> "Three"; 
                case 4 -> "Four"; 
                case 5 -> "Five"; 
                case 6 -> "Six";
                case 7 -> "Seven"; 
                case 8 -> "Eight"; 
                case 9 -> "Nine"; 
                default -> "Invalid";
            };
            
            System.out.println(word);
            
            reverse /= 10; 
            nDigits--; 
            
        }
        
        while(nDigits > 0) {
            System.out.println("Zero");
            nDigits--; 
        }
        
    }
    
    public static int getDigitCount(int number) {
        
        if(number < 0) 
            return -1; 
        
        if(number == 0) 
            return 1; 
        
        int count = 0; 
        
        while(number > 0) {
            count++; 
            number /= 10; 
        }
        
        return count; 
    }
    
    public static int reverse(int number) {
        
        int sign = number < 0 ? -1 : 1; 
        number = Math.abs(number); 
        
        int reverse = 0; 
        
        while(number > 0) {
            
            reverse *= 10; 
            reverse += number % 10; 
            number /= 10; 
            
        }
        
        return reverse * sign; 
            
        
    }
}


```