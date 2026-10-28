## Coding Exercise 004: Developing A 'Barking Dog' Program For Boolean Logic Familiarity

# Developing a "Barking Dog" Program for Boolean Logic Familiarity

## 1. Problem Description

We have a dog that likes to bark. We need to wake up if the dog is barking at night!

Write a method called **`shouldWakeUp()`** that has **2 parameters**.

### Method Signature

```java
public static boolean shouldWakeUp(boolean barking, int hourOfDay)
```

### Parameters

1. **`barking`**
    - Type: `boolean`
    - Represents whether our dog is currently barking.
    - Possible values: `true` or `false`.

2. **`hourOfDay`**
    - Type: `int`
    - Represents the hour of the day.
    - Valid range: `0-23` (24-hour format).

---

## 2. Method Requirements

We have to wake up if the dog is barking **before 8 or after 22 hours**.

### Conditions

1. If the dog is barking and the hour is **before 8**, return:

   ```java
   true
   ```

2. If the dog is barking and the hour is **after 22**, return:

   ```java
   true
   ```

3. In all other cases, return:

   ```java
   false
   ```

4. If `hourOfDay` is less than `0` or greater than `23`, return:

   ```java
   false
   ```

### Important Boundary Conditions

- `hourOfDay < 8` means hours `0` through `7`.
- `hourOfDay > 22` means hour `23`.
- At exactly `8` or `22`, the method should return `false`.
- If `barking == false`, the method should always return `false`.
- An invalid hour should always return `false`.

---

## 3. Examples of Input/Output

### Example 1: Dog Barking at Night

**Method Call:**

```java
shouldWakeUp(true, 1);
```

**Expected Return Value:**

```java
true
```

**Explanation:** The dog is barking at 1 AM, which is before 8 AM.

### Example 2: Dog Not Barking

**Method Call:**

```java
shouldWakeUp(false, 2);
```

**Expected Return Value:**

```java
false
```

**Explanation:** The dog is not barking, so we do not need to wake up.

### Example 3: Dog Barking at 8 AM

**Method Call:**

```java
shouldWakeUp(true, 8);
```

**Expected Return Value:**

```java
false
```

**Explanation:** The hour is exactly `8`, which is not before `8`.

### Example 4: Invalid Hour

**Method Call:**

```java
shouldWakeUp(true, -1);
```

**Expected Return Value:**

```java
false
```

**Explanation:** The `hourOfDay` parameter must be within the valid range `0-23`.

---

## 4. Summary of Test Cases

| Method Call | Expected Result | Reason |
|---|---|---|
| `shouldWakeUp(true, 1)` | `true` | Barking before 8 |
| `shouldWakeUp(false, 2)` | `false` | Dog is not barking |
| `shouldWakeUp(true, 8)` | `false` | Exactly 8 AM |
| `shouldWakeUp(true, -1)` | `false` | Invalid hour |
| `shouldWakeUp(true, 23)` | `true` | Barking after 22 |
| `shouldWakeUp(true, 22)` | `false` | Exactly 22 |
| `shouldWakeUp(true, 7)` | `true` | Barking before 8 |
| `shouldWakeUp(false, 23)` | `false` | Dog is not barking |
| `shouldWakeUp(true, 24)` | `false` | Invalid hour |

---

## 5. Java Concepts to Practice

### Boolean Data Type

The `boolean` data type can store only two values:

```java
boolean barking = true;
boolean notBarking = false;
```

### Logical Operators

| Operator | Name | Description |
|---|---|---|
| `&&` | Logical AND | Both conditions must be true |
| `\|\|` | Logical OR | At least one condition must be true |
| `!` | Logical NOT | Reverses a boolean value |
| `<` | Less than | Checks whether a value is smaller |
| `>` | Greater than | Checks whether a value is larger |

### Conditional Statements

Use `if` and `else` statements with multiple conditions.

```java
if (condition) {
    // Execute when the condition is true
} else {
    // Execute when the condition is false
}
```

---

## 6. Tips and Important Notes

**TIP 1:** Use `if-else` statements with multiple conditions.

**TIP 2:** Pay attention to the difference between `<` and `<=`, especially at hour `8`.

**TIP 3:** Consider using logical operators `&&` and `||` to combine boolean expressions.

**NOTE 1:** The `shouldWakeUp()` method must be declared as `public static`.

**NOTE 2:** The method must return a `boolean` value.

**NOTE 3:** The `hourOfDay` parameter must be between `0` and `23`, inclusive.

**NOTE 4:** Do not add a `main()` method to the solution code.

---

## 7. Final Requirements Checklist

- [ ] Create `public static boolean shouldWakeUp(boolean barking, int hourOfDay)`.
- [ ] Validate that `hourOfDay` is within `0-23`.
- [ ] Return `false` for invalid hours.
- [ ] Check whether the dog is barking.
- [ ] Return `true` if barking before hour `8`.
- [ ] Return `true` if barking after hour `22`.
- [ ] Return `false` in all other cases.
- [ ] Test boundary values such as `0`, `7`, `8`, `22`, and `23`.
- [ ] Do not add a `main()` method.

```java

public class BarkingDog {
     // write code here
     public static boolean shouldWakeUp(boolean isBarking, int hourOfDay){
        if(hourOfDay > 23 || hourOfDay < 0) return false; 

        if(isBarking){
            if(hourOfDay < 8 || hourOfDay > 22) return true; 
        }
        
        return false; 
     }
}


```