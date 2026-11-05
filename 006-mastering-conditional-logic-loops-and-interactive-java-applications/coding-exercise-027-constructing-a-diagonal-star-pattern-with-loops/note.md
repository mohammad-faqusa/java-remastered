## Coding Exercise 027: Constructing A Diagonal Star Pattern With Loops

# Constructing a Diagonal Star Pattern With Loops

Write a method named **`printSquareStar`** with one parameter of type **`int`** named **`number`**.

If **`number < 5`**, the method should **print `"Invalid Value"`**.

The method should **print diagonals to generate a rectangular pattern composed of stars (`*`)**. This should be
accomplished by using loops (see examples below).

## Example Input/Output

### Example 1

**`printSquareStar(5);`** should print the following:

```text
*****
** **
* * *
** **
*****
```

**Explanation:**

1. `*****` — 5 stars
2. `** **` — 2 stars, space, 2 stars
3. `* * *` — 1 star, space, 1 star, space, 1 star
4. `** **` — 2 stars, space, 2 stars
5. `*****` — 5 stars

### Example 2

**`printSquareStar(8);`** should print the following:

```text
********
**    **
* *  * *
*  **  *
*  **  *
* *  * *
**    **
********
```

The patterns above consist of a **number of rows and columns** (where **`number`** is the **number of rows** to print).

For each row or column, stars are printed based on four conditions (**read them carefully**):

- **In the first or last row**
- **In the first or last column**
- **When the row number equals the column number**
- **When the column number equals `number - currentRow + 1`**

## Hints

- Use a **nested loop** (a loop inside another loop).
- To print on the same line, use the **`print`** method instead of **`println`**.

  ```java
  System.out.print(" ");
  ```

  This prints a space and does **not** move to another line.

- To **move to another line**, use an empty **`println`** call.

  ```java
  System.out.println();
  ```

## Notes

- The method **`printSquareStar`** should be defined as **`public static`**, like we have been doing so far in the
  course.
- Do **not** add a **`main`** method to the solution code.

## solution

```java

public class DiagonalStar {
    // write code here

    public static void printSquareStar(int number) {

        if (number < 5) {
            System.out.println("Invalid Value");
            return;
        }

        for (int i = 1; i <= number; i++) {

            if (i == 1 || i == number) {
                for (int j = 1; j <= number; j++) {
                    System.out.print("*");
                }
                System.out.println("");
                continue;
            }

            for (int j = 1; j <= number; j++) {


                if (j == 1 || j == number) {
                    System.out.print("*");
                    continue;
                }
                if (j == i || j == number - i + 1) {
                    System.out.print("*");
                    continue;
                }

                System.out.print(" ");


            }
            System.out.println("");
        }

    }
}
```