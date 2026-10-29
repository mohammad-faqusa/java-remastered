## Coding Exercise 011: Crafting An Equality Printer To Explore Multiple Conditional Checks In Java

# Exercise: Equality Printer (Multiple Conditional Checks)

Write a Java method named `printEqual` that compares three integer parameters and prints a message based on their
equality.

---

## Method Specification

* **Method Name:** `printEqual`
* **Access Modifiers:** `public static`
* **Return Type:** `void` (does not return anything)
* **Parameters:** `int a`, `int b`, `int c` (three integers)

---

## Logic & Evaluation Rules

Evaluate the conditions in the following priority order:

1. **Invalid Value Check:**
    * If any of the parameters is less than 0 (`< 0`), print exactly:
      ```text
      Invalid Value
      ```

2. **All Equal Check:**
    * If all three numbers are equal (`a == b && b == c`), print exactly:
      ```text
      All numbers are equal
      ```

3. **All Different Check:**
    * If all three numbers are distinct from one another (`a != b && a != c && b != c`), print exactly:
      ```text
      All numbers are different
      ```

4. **Default / Mixed Case:**
    * Otherwise (two numbers are equal and one is different), print exactly:
      ```text
      Neither all are equal or different
      ```

---

## Example Test Cases

| Method Call               | Output                               | Explanation                 |
|:--------------------------|:-------------------------------------|:----------------------------|
| `printEqual(1, 1, 1);`    | `All numbers are equal`              | All three values match      |
| `printEqual(1, 1, 2);`    | `Neither all are equal or different` | Two match, one is distinct  |
| `printEqual(-1, -1, -1);` | `Invalid Value`                      | Parameters are negative     |
| `printEqual(1, 2, 3);`    | `All numbers are different`          | All three values are unique |

---

## Important Rules

* The method must be declared as `public static`.
* Do **not** add a `main` method to your solution code.
* Match the exact spelling, capitalization, and spaces — extra or missing spaces will cause tests to fail.

## solution :

```java
public class IntEqualityPrinter {
    // write code here
    public static void printEqual(int num1, int num2, int num3) {
        if (num1 < 0 || num2 < 0 || num3 < 0) {
            System.out.println("Invalid Value");
            return;
        }

        int count = 0;

        if (num1 == num2)
            count++;
        if (num3 == num2)
            count++;
        if (num1 == num3)
            count++;

        if (count == 3) {
            System.out.println("All numbers are equal");
            return;
        }
        if (count == 1) {
            System.out.println("Neither all are equal or different");
            return;
        }
        System.out.print("All numbers are different");

    }
}
```