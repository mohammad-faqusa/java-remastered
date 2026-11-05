## Coding Exercise 015: Summing Odd Numbers In A Specified Range

# Summing Odd Numbers in a Specified Range

## Challenge Requirements

### 1. Create the `isOdd` Method

Write a method called **`isOdd`** with an **`int`** parameter named `number`. The method must return a `boolean`.

- Check whether `number > 0`. If not, return `false`.
- If `number` is odd, return `true`.
- Otherwise, return `false`.

### 2. Create the `sumOdd` Method

Write a second method called **`sumOdd`** with two **`int`** parameters:

- **`start`** — The beginning of the range.
- **`end`** — The end of the range.

The method must:

1. Use a **`for` loop** to iterate through the range, including `end`.
2. Call the **`isOdd`** method to determine whether each number is odd.
3. Calculate the sum of all odd numbers within the range.
4. Return the calculated sum.

### 3. Input Validation

The following conditions must be satisfied:

- `start > 0`
- `end > 0`
- `end >= start`

If any condition is not satisfied, return **`-1`** to indicate invalid input.

---

## Example Input/Output

| Method Call         | Expected Return Value |
|---------------------|----------------------:|
| `sumOdd(1, 100)`    |                `2500` |
| `sumOdd(-1, 100)`   |                  `-1` |
| `sumOdd(100, 100)`  |                   `0` |
| `sumOdd(13, 13)`    |                  `13` |
| `sumOdd(100, -100)` |                  `-1` |
| `sumOdd(100, 1000)` |              `247500` |

**Explanation:** `sumOdd(13, 13)` returns `13` because the range contains only one number, and that number is odd.

---

## Tip

Use the **remainder operator (`%`)** to determine whether a number is odd.

## Important Notes

- Both methods must be declared **`public static`**.
- Do **not** add a `main` method to your solution.
- The `sumOdd` method must call `isOdd` to check each number.
- The range must be **inclusive** of both `start` and `end`.

```java

public class SumOddRange {
    // write code here

    public static boolean isOdd(int number) {
        if (number < 0)
            return false;


        if (number % 2 != 0)
            return true;

        return false;

    }

    public static int sumOdd(int start, int end) {
        int sum = 0;
        if (start > end) return -1;
        if (start < 0 || end < 0) return -1;
        for (int i = start; i <= end; i++) {
            if (isOdd(i))
                sum += i;
        }
        return sum;
    }
}
```