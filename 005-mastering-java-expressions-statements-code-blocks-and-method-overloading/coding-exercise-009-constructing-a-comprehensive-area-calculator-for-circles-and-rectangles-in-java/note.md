## Coding Exercise 009: Constructing A Comprehensive Area Calculator For Circles And Rectangles In Java

# Exercise: Comprehensive Area Calculator (Circles & Rectangles)

Write a Java class named `AreaCalculator` that calculates the area of a circle and a rectangle using method overloading.

---

## 1. Circle Area Method

Write a method named `area` with **one** `double` parameter named `radius`.

- **Return type:** `double` (returns the area of the circle).
- **Validation:** If `radius < 0`, return `-1.0` to indicate an invalid value.
- **Formula:** `Math.PI * radius * radius`

---

## 2. Rectangle Area Method (Overloaded)

Write an overloaded method named `area` with **two** `double` parameters: `x` and `y` (representing the sides of the rectangle).

- **Return type:** `double` (returns the area of the rectangle).
- **Validation:** If `x < 0` or `y < 0` (or both), return `-1.0` to indicate an invalid value.
- **Formula:** `x * y`

---

## Formulas & Constants

- **Pi constant:** Use Java's built-in `Math.PI`
- **Circle area:** `Math.PI * radius * radius`
- **Rectangle area:** `x * y`

---

## Example Test Cases

| Method Call | Expected Output | Explanation |
| :--- | :--- | :--- |
| `area(5.0)` | `78.53981633974483` | Valid radius |
| `area(-1)` | `-1.0` | Invalid (negative radius) |
| `area(5.0, 4.0)` | `20.0` | Valid sides (`5.0 * 4.0`) |
| `area(-1.0, 4.0)` | `-1.0` | Invalid (parameter `x` is negative) |

---

## Important Rules

1. Define all methods as `public static`.
2. Do **not** include a `main` method in your solution code.

## solution 

```java

public class AreaCalculator {
    // write code here
    public static double area(double radius){
        if(radius < 0) return -1.0 ;
        return Math.PI * area(radius, radius);
    }
    public static double area(double x, double y){
        if(x < 0 || y < 0 ) return -1.0;
        return x * y;
    }
}

```