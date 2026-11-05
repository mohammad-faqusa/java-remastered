## Coding Exercise 025: Managing Flour Pack Requirements With Limited Bucket Sizes

# Managing Flour Pack Requirements With Limited Bag Sizes

## 1. Challenge Requirements

Write a method named **`canPack`** with three parameters of type **`int`**:

- **`bigCount`** — The number of available big flour bags, each containing **5 kilograms**.
- **`smallCount`** — The number of available small flour bags, each containing **1 kilogram**.
- **`goal`** — The exact amount of flour, in kilograms, required to assemble a package.

The method must:

1. Accept three integer parameters.
2. Check whether any parameter is negative.
3. Return **`false`** if `bigCount`, `smallCount`, or `goal` is negative.
4. Determine whether the available bags can produce exactly `goal` kilograms.
5. Use **whole bags only**. Bags cannot be opened or divided.
6. Allow unused bags to remain after reaching the goal.
7. Return **`true`** if an exact combination is possible.
8. Otherwise, return **`false`**.

---

## 2. Example Input/Output

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `canPack(1, 0, 4)` | `false` | One 5 kg bag cannot provide exactly 4 kg. |
| `canPack(1, 0, 5)` | `true` | One big bag provides exactly 5 kg. |
| `canPack(0, 5, 4)` | `true` | Four small bags provide 4 kg; one remains unused. |
| `canPack(2, 2, 11)` | `true` | Two big bags and one small bag provide 11 kg. |
| `canPack(-3, 2, 12)` | `false` | `bigCount` is negative. |

### Additional Examples

| Method Call | Expected Return Value | Explanation |
|---|---|---|
| `canPack(2, 0, 9)` | `false` | Two 5 kg bags cannot produce exactly 9 kg. |
| `canPack(1, 5, 9)` | `true` | One big bag and four small bags provide 9 kg. |
| `canPack(2, 3, 13)` | `true` | 10 + 3 = 13 kg. |
| `canPack(2, 3, 14)` | `false` | Only 13 kg of flour is available. |
| `canPack(3, 0, 10)` | `true` | Two big bags provide 10 kg; one remains unused. |
| `canPack(0, 0, 0)` | `true` | No bags are needed to reach a goal of zero. |
| `canPack(1, 0, 0)` | `true` | Use no bags; the big bag remains unused. |
| `canPack(1, -1, 5)` | `false` | `smallCount` is negative. |

---

## 3. Understanding the Challenge

The main objective is to determine whether the available flour bags can be combined to produce an **exact target weight**.

There are two types of bags:

| Bag Type | Weight per Bag |
|---|---:|
| Big bag | 5 kg |
| Small bag | 1 kg |

### Example 1 — Exact Combination Is Possible

```text
bigCount   = 1
smallCount = 5
goal       = 9
```

Available flour:

```text
1 big bag   = 5 kg
5 small bags = 5 kg

Total available = 10 kg
```

However, the goal is only `9` kilograms.

We can select:

```text
1 big bag    = 5 kg
4 small bags = 4 kg

Total used = 9 kg
```

One small bag remains unused.

**Expected result: `true`**

### Example 2 — Enough Flour, but No Exact Combination

```text
bigCount   = 2
smallCount = 0
goal       = 9
```

Available flour:

```text
2 big bags = 10 kg
```

Although the total available flour exceeds the goal, the only possible amounts are:

```text
0 kg
5 kg
10 kg
```

We cannot produce exactly `9` kg without dividing a bag.

**Expected result: `false`**

**Important:** Having enough total flour does not automatically mean an exact package can be assembled.

---

## 4. Understanding the Mathematical Condition

The total weight of the selected bags must equal the goal.

Let:

- `bigUsed` represent the number of big bags selected.
- `smallUsed` represent the number of small bags selected.

The required equation is:

```text
5 × bigUsed + smallUsed = goal
```

The selected quantities must satisfy:

```text
0 <= bigUsed <= bigCount

0 <= smallUsed <= smallCount
```

Both quantities must be whole numbers.

The method should return `true` only if there is a combination satisfying all these conditions.

---

## 5. Tips for Solving the Challenge

### Tip 1 — Validate the Input

All three parameters must be nonnegative.

Invalid examples:

```java
canPack(-1, 2, 5);
canPack(1, -2, 5);
canPack(1, 2, -5);
```

Each must return `false`.

**Remember:** Zero is a valid value for any parameter.

### Tip 2 — Calculate the Available Flour

The total amount of available flour is:

```text
Total = bigCount × 5 + smallCount
```

For example:

```text
bigCount   = 2
smallCount = 3

Total = 2 × 5 + 3
Total = 13 kg
```

If the total available flour is less than the goal, the package cannot be assembled.

However, this check alone is insufficient because bags cannot be divided.

**Java insight:** For very large `int` values, calculating the total with ordinary integer arithmetic may overflow. A wider type such as `long` can be used for this calculation.

### Tip 3 — Understand Integer Division

A big bag contains exactly `5` kg.

Integer division can help determine how many complete big bags fit within the goal.

```java
int neededBigBags = goal / 5;
```

For example:

```java
9 / 5;  // 1
12 / 5; // 2
23 / 5; // 4
```

Java integer division discards the fractional part.

**Important:** You cannot use more big bags than `bigCount`, even if the goal could accommodate additional big bags.

### Tip 4 — Use the Remainder Operator

The remainder operator `%` determines how much weight remains after using complete groups of 5 kilograms.

Examples:

```java
9 % 5;  // 4
12 % 5; // 2
23 % 5; // 3
```

If enough big bags are available to cover all possible 5 kg groups, the remainder represents the number of 1 kg bags needed.

If fewer big bags are available, more small bags may be required.

### Tip 5 — Compare the Remaining Weight With Small Bags

After choosing the number of big bags to use, determine the remaining weight needed.

```text
remaining = goal - (bigUsed × 5)
```

The package can be completed if:

```text
remaining <= smallCount
```

Provided that the selected number of big bags is valid and `remaining` is nonnegative.

---

## 6. Step-by-Step Example

Consider:

**`canPack(2, 2, 11)`**

### Step 1 — Validate the Inputs

| Parameter | Value | Valid? |
|---|---:|---|
| `bigCount` | 2 | Yes |
| `smallCount` | 2 | Yes |
| `goal` | 11 | Yes |

All parameters are nonnegative.

### Step 2 — Calculate Available Flour

```text
Big bags:   2 × 5 = 10 kg
Small bags: 2 × 1 =  2 kg

Total available = 12 kg
```

The available flour is sufficient.

### Step 3 — Select Big Bags

Two complete big bags provide:

```text
2 × 5 = 10 kg
```

### Step 4 — Calculate the Remaining Weight

```text
goal = 11

remaining = 11 - 10
remaining = 1 kg
```

### Step 5 — Check Small Bags

```text
smallCount = 2

Required small bags = 1
```

There are enough small bags.

**Expected result: `true`**

---

## 7. Important Edge Cases

### Case 1 — Not Enough Total Flour

```java
canPack(1, 2, 10);
```

Available flour:

```text
5 + 2 = 7 kg
```

Since `7 < 10`:

**Expected result: `false`**

### Case 2 — Enough Flour, but Incorrect Bag Sizes

```java
canPack(2, 0, 9);
```

Available flour:

```text
10 kg
```

However, the goal requires `9` kg, and neither big bag can be divided.

**Expected result: `false`**

### Case 3 — More Bags Than Needed

```java
canPack(3, 5, 10);
```

We can select two big bags:

```text
2 × 5 = 10 kg
```

The remaining bags do not need to be used.

**Expected result: `true`**

### Case 4 — Only Small Bags

```java
canPack(0, 8, 6);
```

Six small bags can provide exactly `6` kg.

**Expected result: `true`**

### Case 5 — Only Big Bags

```java
canPack(3, 0, 12);
```

Three big bags provide up to `15` kg, but no combination provides exactly `12` kg.

**Expected result: `false`**

### Case 6 — Goal Equals Zero

```java
canPack(0, 0, 0);
```

A goal of zero kilograms requires no bags.

**Expected result: `true`**

### Case 7 — One Big Bag Is Too Large

```java
canPack(1, 0, 4);
```

The big bag contains `5` kg, but the goal is `4` kg.

Since the bag cannot be divided:

**Expected result: `false`**

---

## 8. Advanced Insight — Choosing Big Bags Greedily

A useful optimization is to consider using as many complete big bags as possible without exceeding the goal or the available quantity.

For example:

```text
bigCount   = 3
smallCount = 4
goal       = 12
```

The goal can accommodate at most two big bags:

```text
12 / 5 = 2
```

Two big bags provide:

```text
2 × 5 = 10 kg
```

Remaining weight:

```text
12 - 10 = 2 kg
```

Since four small bags are available, the package can be assembled.

### Why Can This Greedy Approach Work?

Each big bag always weighs `5` kg, and each small bag weighs `1` kg.

Using one additional big bag reduces the required small-bag count by exactly five.

Therefore, among combinations that do not exceed the goal, selecting the maximum possible number of big bags minimizes the number of small bags needed.

If the remaining amount cannot be covered by the available small bags, choosing fewer big bags would only increase the required small-bag count.

This is why a greedy strategy works for this specific problem.

**Important:** Greedy algorithms do not solve every combination problem. Their correctness depends on the constraints and structure of the problem.

---

## 9. Understanding Greedy Algorithms

A **greedy algorithm** makes a locally optimal choice at each step, hoping to produce an overall optimal solution.

For this challenge, the locally optimal choice is to use the greatest feasible number of big bags.

### Example

```text
bigCount   = 5
smallCount = 3
goal       = 17
```

The goal can accommodate three complete big bags:

```text
17 / 5 = 3
```

Three big bags provide:

```text
3 × 5 = 15 kg
```

The remaining weight is:

```text
17 - 15 = 2 kg
```

Two small bags are available from the three supplied.

**Expected result: `true`**

This approach avoids trying every possible bag combination.

---

## 10. Important Java Concepts

| Concept | Purpose |
|---|---|
| `int` | Stores integer values |
| `boolean` | Represents `true` or `false` |
| `<` | Checks whether a parameter is negative |
| `>=` | Checks whether enough weight is available |
| `<=` | Checks whether a quantity is within a limit |
| `&&` | Combines conditions that must all be satisfied |
| `\|\|` | Combines alternative conditions |
| `/` | Calculates how many complete big bags fit into the goal |
| `%` | Calculates the remainder after division |
| `*` | Calculates total weight from bag quantities |
| `-` | Calculates the remaining weight |
| `Math.min()` | Selects the smaller of two quantities |
| `if` | Performs validation and conditional checks |
| `return` | Returns the boolean result and exits the method |

---

## 11. Important Notes

- The method must be named **`canPack`**.
- It must accept exactly three `int` parameters.
- The parameters must be named `bigCount`, `smallCount`, and `goal`.
- The method must return a **`boolean`**.
- It must be declared **`public static`**.
- Each big bag contains exactly **5 kilograms**.
- Each small bag contains exactly **1 kilogram**.
- If any parameter is negative, return **`false`**.
- The selected bags must provide exactly `goal` kilograms.
- Bags cannot be divided.
- Not all available bags must be used.
- Having enough total flour does not guarantee that the goal can be reached.
- Zero is a valid parameter value.
- A loop is **not required** for this challenge.
- Integer division and the remainder operator are useful tools.
- Avoid unnecessary calculations that may overflow the `int` range.
- Do **not** add a `main` method to the solution code.

---

## 12. Key Concepts to Practice

1. Input validation.
2. Working with multiple parameters.
3. Understanding exact-sum constraints.
4. Integer division.
5. The remainder operator `%`.
6. Using multiplication to calculate quantities.
7. Using subtraction to calculate remaining amounts.
8. Comparing available resources with required resources.
9. Handling zero and negative values.
10. Understanding integer overflow.
11. Using logical operators.
12. Returning boolean values.
13. Applying greedy algorithms.
14. Understanding when greedy strategies are correct.
15. Avoiding unnecessary loops.
16. Solving problems through mathematical reasoning.

---

## 13. Challenge Completion Checklist

- [ ] Create `canPack(int bigCount, int smallCount, int goal)`.
- [ ] Validate all three parameters.
- [ ] Return `false` for negative inputs.
- [ ] Account for the 5 kg weight of each big bag.
- [ ] Account for the 1 kg weight of each small bag.
- [ ] Ensure the goal is reached exactly.
- [ ] Never divide a bag.
- [ ] Allow unused bags.
- [ ] Handle cases where the goal is smaller than 5 kg.
- [ ] Handle cases where only big bags are available.
- [ ] Handle cases where only small bags are available.
- [ ] Handle a goal of zero.
- [ ] Test all provided examples.
- [ ] Ensure the method is `public static`.
- [ ] Do not add a `main` method.

**Challenge Goal:** Implement `canPack(int bigCount, int smallCount, int goal)` independently using input validation, integer arithmetic, logical conditions, and resource-allocation reasoning.

**Main Lesson:** The total amount of available flour is not enough to determine whether a package can be assembled. You must verify that a combination of complete 5 kg and 1 kg bags can produce exactly the required weight.


## solution 

```java

public class FlourPacker {
    // write code here
    
    public static boolean canPack(int bigCount, int smallCount, int goal) {
        
        if(bigCount < 0 || smallCount < 0 || goal < 0) 
            return false; 
            
        
        if(bigCount * 5 + smallCount < goal)
            return false; 
        
        if(goal % 5 != 0 && smallCount < goal % 5)
            return false; 
        
        return true; 
    }
}


```