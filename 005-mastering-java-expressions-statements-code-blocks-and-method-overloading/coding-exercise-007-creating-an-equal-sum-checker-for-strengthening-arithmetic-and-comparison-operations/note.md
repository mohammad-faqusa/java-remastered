## Coding Exercise 007: Creating An Equal Sum Checker For Strengthening Arithmetic And Comparison Operations

# Creating an Equal Sum Checker for Strengthening Arithmetic and Comparison Operations

## 1. Problem Description

Write a method called **`hasEqualSum()`** that has **3 parameters** of type **`int`**.

The method should return a **`boolean`** value indicating whether the sum of the first and second parameters is equal to the third parameter.

### Method Signature

```java
public static boolean hasEqualSum(int first, int second, int third)
```

### Parameters

1. **`first`**
    - Type: `int`
    - Represents the first number.

2. **`second`**
    - Type: `int`
    - Represents the second number.

3. **`third`**
    - Type: `int`
    - Represents the expected sum.

### Requirements

1. Calculate the sum of the first and second parameters.
2. Compare the calculated sum with the third parameter.
3. If the sum is equal to the third parameter, return:

   ```java
   true
   ```

4. Otherwise, return:

   ```java
   false
   ```

---

## 2. Examples of Input/Output

### Example 1: Unequal Sum

**Method Call:**

```java
hasEqualSum(1, 1, 1);
```

**Expected Return Value:**

```java
false
```

**Explanation:**

```text
1 + 1 = 2
2 != 1
```

The sum of the first two parameters is not equal to the third parameter.

### Example 2: Equal Sum

**Method Call:**

```java
hasEqualSum(1, 1, 2);
```

**Expected Return Value:**

```java
true
```

**Explanation:**

```text
1 + 1 = 2
2 == 2
```

The sum of the first two parameters is equal to the third parameter.

### Example 3: Equal Sum with Negative Numbers

**Method Call:**

```java
hasEqualSum(1, -1, 0);
```

**Expected Return Value:**

```java
true
```

**Explanation:**

```text
1 + (-1) = 0
0 == 0
```

Adding `-1` to `1` produces `0`, which equals the third parameter.

---

## 3. Summary of Test Cases

| Method Call | Expected Result | Explanation |
|---|---|---|
| `hasEqualSum(1, 1, 1)` | `false` | `1 + 1 != 1` |
| `hasEqualSum(1, 1, 2)` | `true` | `1 + 1 == 2` |
| `hasEqualSum(1, -1, 0)` | `true` | `1 + (-1) == 0` |

---

## 4. Java Concepts to Practice

### Arithmetic Addition Operator (`+`)

The addition operator is used to calculate the sum of two numbers.

**Java Example:**

```java
int first = 10;
int second = 20;

int sum = first + second;

System.out.println(sum);
```

**Expected Console Output:**

```text
30
```

### Equality Operator (`==`)

The equality operator compares two values and produces a `boolean` result.

**Java Example:**

```java
int first = 10;
int second = 20;
int third = 30;

boolean result = (first + second) == third;

System.out.println(result);
```

**Expected Console Output:**

```text
true
```

### Equality vs. Assignment

Do not confuse the equality operator `==` with the assignment operator `=`.

| Operator | Name | Purpose |
|---|---|---|
| `+` | Addition | Adds two numbers |
| `==` | Equality | Checks whether two values are equal |
| `!=` | Inequality | Checks whether two values are different |
| `=` | Assignment | Assigns a value to a variable |

### Boolean Return Values

A method with return type `boolean` must return either `true` or `false`.

**Java Example:**

```java
public static boolean isPositive(int number) {
    if (number > 0) {
        return true;
    } else {
        return false;
    }
}
```

---

## 5. Tips and Important Notes

**TIP 1:** Use the addition operator `+` to calculate the sum of the first two parameters.

**TIP 2:** Use the equality operator `==` to compare the calculated sum with the third parameter.

**TIP 3:** Remember that comparison expressions evaluate to `boolean` values.

**TIP 4:** Make sure your solution handles positive numbers, negative numbers, and zero.

**NOTE 1:** The `hasEqualSum()` method must be declared as `public static`.

**NOTE 2:** All three parameters must be of type `int`.

**NOTE 3:** The method must return a `boolean` value.

**NOTE 4:** Do not add a `main()` method to the solution code.

---

## 6. Final Requirements Checklist

- [ ] Create `public static boolean hasEqualSum(int first, int second, int third)`.
- [ ] Accept three parameters of type `int`.
- [ ] Calculate the sum of the first and second parameters.
- [ ] Compare the sum with the third parameter using `==`.
- [ ] Return `true` when the values are equal.
- [ ] Return `false` when the values are not equal.
- [ ] Handle negative numbers correctly.
- [ ] Handle zero correctly.
- [ ] Test all provided examples.
- [ ] Do not add a `main()` method.


```java

public class EqualSumChecker {
    // write code here
    public static boolean hasEqualSum(int num1, int num2, int sum){
        return num1 + num2 == sum ; 
    }
}

```

