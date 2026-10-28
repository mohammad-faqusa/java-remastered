# Implementing a Speed Converter to Practice Basic Java Arithmetic and Output

## 1. Create the `toMilesPerHour()` Method

Write a method called **`toMilesPerHour`** that has **1 parameter** of type **`double`** with the name **`kilometersPerHour`**.

This method needs to return the rounded value of the calculation as type **`long`**.

### Requirements

- If `kilometersPerHour < 0`, return `-1` to indicate an invalid value.
- Otherwise, calculate miles per hour, round the result, and return it.
- Use `Math.round()` for rounding.

### Examples of Input/Output

| Method Call | Expected Return Value |
|---|---|
| `toMilesPerHour(0);` | `0` |
| `toMilesPerHour(1.5);` | `1` |
| `toMilesPerHour(10.25);` | `6` |
| `toMilesPerHour(-5.6);` | `-1` |
| `toMilesPerHour(25.42);` | `16` |
| `toMilesPerHour(75.114);` | `47` |

---

## 2. Create the `printConversion()` Method

Write another method called **`printConversion`** that has **1 parameter** of type **`double`** with the name **`kilometersPerHour`**.

This method should **not return anything (`void`)**.

### Requirements

1. Calculate `milesPerHour` from the `kilometersPerHour` parameter.
2. Print a message in the following format:

   ```text
   XX km/h = YY mi/h
   ```

   Where:
    - **XX** represents the original value of `kilometersPerHour`.
    - **YY** represents the rounded `milesPerHour`.

3. If `kilometersPerHour < 0`, print:

   ```text
   Invalid Value
   ```

### Examples of Input/Output

| Method Call | Expected Console Output |
|---|---|
| `printConversion(0);` | `0.0 km/h = 0 mi/h` |
| `printConversion(1.5);` | `1.5 km/h = 1 mi/h` |
| `printConversion(10.25);` | `10.25 km/h = 6 mi/h` |
| `printConversion(-5.6);` | `Invalid Value` |
| `printConversion(25.42);` | `25.42 km/h = 16 mi/h` |
| `printConversion(75.114);` | `75.114 km/h = 47 mi/h` |

---

## 3. Understanding `Math.round()`

Use the method **`Math.round()`** to round the calculated miles per hour.

### How Does `Math.round()` Work?

`Math.round()` is a built-in Java math method.

For a `double` argument, it returns the nearest `long`, with ties rounded toward positive infinity.

For ordinary finite values within the `long` range, the operation is equivalent to:

1. Add `0.5` to the number.
2. Apply the floor operation.
3. Convert the result to type `long`.

### Java Code Example

```java
double number = 1.5;
long rounded = Math.round(number);

System.out.println("rounded= " + rounded);
System.out.println("with 3.9= " + Math.round(3.9));
System.out.println("with 4.5= " + Math.round(4.5));

int sum = 45;
int count = 10;

// Typecasting so the result is double:
// double / int -> double
double average = (double) sum / count;

long roundedAverage = Math.round(average);

System.out.println("average= " + average);
System.out.println("roundedAverage= " + roundedAverage);
```

### Expected Console Output

```text
rounded= 2
with 3.9= 4
with 4.5= 5
average= 4.5
roundedAverage= 5
```

---

## 4. Conversion Formula

**1 mile per hour = 1.609 kilometers per hour**

Therefore, the conversion formula is:

```java
milesPerHour = kilometersPerHour / 1.609;
```

To round the calculated result:

```java
long roundedMilesPerHour = Math.round(kilometersPerHour / 1.609);
```

---

## 5. Tips and Important Notes

> **TIP:** In `printConversion()`, call the `toMilesPerHour()` method instead of duplicating the conversion logic.

**NOTE 1:** All methods should be defined as `public static`.

**NOTE 2:** The `toMilesPerHour()` method must return a `long`.

**NOTE 3:** The `printConversion()` method must return `void`.

**NOTE 4:** Do not add a `main()` method to the solution code.

---

## 6. Final Requirements Checklist

- [ ] Create `public static long toMilesPerHour(double kilometersPerHour)`.
- [ ] Return `-1` for negative values.
- [ ] Convert kilometers per hour to miles per hour.
- [ ] Round using `Math.round()`.
- [ ] Create `public static void printConversion(double kilometersPerHour)`.
- [ ] Print `Invalid Value` for negative input.
- [ ] Print the formatted conversion result.
- [ ] Reuse `toMilesPerHour()` inside `printConversion()`.
- [ ] Do not add a `main()` method.