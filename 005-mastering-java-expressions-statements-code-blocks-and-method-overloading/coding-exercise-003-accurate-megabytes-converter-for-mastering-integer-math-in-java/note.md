## Coding Exercise 003: Accurate MegaBytes Converter For Mastering Integer Math In Java
# Accurate MegaBytes Converter for Mastering Integer Math in Java

## 1. Create the `printMegaBytesAndKiloBytes()` Method

Write a method called **`printMegaBytesAndKiloBytes`** that has **1 parameter** of type **`int`** with the name **`kiloBytes`**.

The method should **not return anything (`void`)**. It needs to calculate the megabytes and remaining kilobytes from the `kiloBytes` parameter.

### Method Signature

```java
public static void printMegaBytesAndKiloBytes(int kiloBytes)
```

### Requirements

1. Calculate the number of **megabytes** from `kiloBytes`.
2. Calculate the **remaining kilobytes**.
3. Print a message in the following format:

   ```text
   XX KB = YY MB and ZZ KB
   ```

   Where:
    - **XX** represents the original value of `kiloBytes`.
    - **YY** represents the calculated megabytes.
    - **ZZ** represents the remaining kilobytes.

4. If `kiloBytes < 0`, print:

   ```text
   Invalid Value
   ```

### Example

When `kiloBytes` is `2500`, the method should print:

```text
2500 KB = 2 MB and 452 KB
```

---

## 2. Examples of Input/Output

### Example 1: Positive Input

**Method Call:**

```java
printMegaBytesAndKiloBytes(2500);
```

**Expected Console Output:**

```text
2500 KB = 2 MB and 452 KB
```

### Example 2: Negative Input

**Method Call:**

```java
printMegaBytesAndKiloBytes(-1024);
```

**Expected Console Output:**

```text
Invalid Value
```

**Explanation:** The parameter is less than `0`, so the input is invalid.

### Example 3: Larger Input

**Method Call:**

```java
printMegaBytesAndKiloBytes(5000);
```

**Expected Console Output:**

```text
5000 KB = 4 MB and 904 KB
```

---

## 3. Understanding the Conversion

### Conversion Rate

**1 MB = 1024 KB**

To solve this challenge, you need to calculate two values:

1. **Megabytes:** The number of complete megabytes in the input.
2. **Remaining Kilobytes:** The kilobytes left after extracting complete megabytes.

### Java Operators to Use

| Operator | Name | Purpose |
|---|---|---|
| `/` | Division | Calculate complete megabytes |
| `%` | Remainder (modulo) | Calculate remaining kilobytes |

> **TIP:** Use the remainder operator `%` to calculate the kilobytes that remain after conversion.

---

## 4. Tips and Important Notes

**TIP 1:** Be extremely careful about spaces in the printed message.

The required format is:

```text
XX KB = YY MB and ZZ KB
```

**TIP 2:** Use the remainder operator `%`.

**TIP 3:** Remember the conversion:

```text
1 MB = 1024 KB
```

**NOTE 1:** Do not set the `kiloBytes` parameter value inside your method.

**NOTE 2:** The solution will not be accepted if there are extra spaces in the output.

**NOTE 3:** The `printMegaBytesAndKiloBytes()` method must be defined as `public static`.

**NOTE 4:** The method must return `void`.

**NOTE 5:** Do not add a `main()` method to the solution code.

---

## 5. Final Requirements Checklist

- [ ] Create `public static void printMegaBytesAndKiloBytes(int kiloBytes)`.
- [ ] Check whether `kiloBytes` is negative.
- [ ] Print `Invalid Value` for negative input.
- [ ] Calculate the complete megabytes using integer arithmetic.
- [ ] Calculate the remaining kilobytes using the `%` operator.
- [ ] Print the result in the required format.
- [ ] Ensure there are no extra spaces in the output.
- [ ] Do not overwrite the `kiloBytes` parameter.
- [ ] Do not add a `main()` method.

```java

public class MegaBytesConverter {
    // write code here
    
    public static void printMegaBytesAndKiloBytes(int kiloBytes) {
        int megaBytes = kiloBytes/1024; 
        int remainedBytes = kiloBytes % 1024; 
        System.out.print(kiloBytes + " KB = " + megaBytes +  " MB and " + remainedBytes + " KB");
    }
}
```