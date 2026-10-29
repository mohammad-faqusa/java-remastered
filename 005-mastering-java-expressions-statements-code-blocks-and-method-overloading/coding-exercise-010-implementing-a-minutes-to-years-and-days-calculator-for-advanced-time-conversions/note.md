## Coding Exercise 010: Implementing A Minutes-To-Years-And-Days Calculator For Advanced Time Conversions


# Exercise: Minutes to Years and Days Calculator

Write a Java method named `printYearsAndDays` that converts a given number of minutes into years and days.

---

## Method Specification

* **Method Name:** `printYearsAndDays`
* **Access Modifier:** `public static`
* **Return Type:** `void` (does not return anything)
* **Parameter:** `long minutes`

---

## Requirements

1. **Validation:**
    * If `minutes < 0`, print exactly:
      ```text
      Invalid Value
      ```

2. **Calculation & Output:**
    * If `minutes >= 0`, calculate the total years and remaining days, then print the result in this exact format:
      ```text
      XX min = YY y and ZZ d
      ```
    * **`XX`** = original `minutes` parameter
    * **`YY`** = calculated years
    * **`ZZ`** = remaining days

---

## Conversion Reference

* $1\text{ hour} = 60\text{ minutes}$
* $1\text{ day} = 24\text{ hours} = 1{,}440\text{ minutes}\ (60 \times 24)$
* $1\text{ year} = 365\text{ days} = 525{,}600\text{ minutes}\ (1{,}440 \times 365)$

> **Tip:** Use integer division (`/`) to find whole units and the remainder operator (`%`) to get leftover values.

---

## Example Test Cases

| Method Call | Output |
| :--- | :--- |
| `printYearsAndDays(525600);` | `525600 min = 1 y and 0 d` |
| `printYearsAndDays(1051200);` | `1051200 min = 2 y and 0 d` |
| `printYearsAndDays(561600);` | `561600 min = 1 y and 25 d` |
| `printYearsAndDays(-525600);` | `Invalid Value` |

---

## Important Rules

* The method must be defined as `public static`.
* Do **not** add a `main` method to your solution code.
* Be extra careful with exact spacing — extra or missing spaces will cause tests to fail.

```java

public class MinutesToYearsDaysCalculator {
    // write code here
    public static void printYearsAndDays(long minutes){
        if(minutes < 0){
            System.out.print("Invalid Value");
            return;
        }
        int years = (int)(minutes / (365 * 24 * 60 )); 
        int days = (int)(minutes % (365 * 24 * 60 ))/(24 * 60);

        System.out.print(minutes + " min = " + years+" y and " + days + " d"  );

    }
}

```