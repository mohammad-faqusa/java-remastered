## Coding Exercise 012: Designing A 'Playing Cat' Logic Program To Refine Conditional Implementation


# Exercise: Playing Cat (Conditional Logic)

Write a Java method named `isCatPlaying` that determines whether a cat is playing based on the current season and temperature.

---

## Background

Cats spend most of the day playing when the temperature is comfortable:
* **Normal Range:** Cats play if the temperature is between **25 and 35** (inclusive).
* **Summer Range:** During the summer, the upper limit raises to **45** (inclusive), so the valid range becomes **25 to 45** (inclusive).

---

## Method Specification

* **Method Name:** `isCatPlaying`
* **Access Modifiers:** `public static`
* **Return Type:** `boolean` (`true` if the cat is playing, `false` otherwise)
* **Parameters:**
    * `boolean summer`: whether or not it is summer
    * `int temperature`: the current temperature

---

## Temperature Thresholds

| Season | Minimum (Inclusive) | Maximum (Inclusive) |
| :--- | :--- | :--- |
| **Not Summer** (`summer == false`) | `25` | `35` |
| **Summer** (`summer == true`) | `25` | `45` |

---

## Example Test Cases

| Method Call | Expected Return | Explanation |
| :--- | :--- | :--- |
| `isCatPlaying(true, 10)` | `false` | Below lower limit (`25`) |
| `isCatPlaying(false, 36)` | `false` | Above non-summer limit (`35`) |
| `isCatPlaying(false, 35)` | `true` | At upper limit for non-summer (`35`) |
| `isCatPlaying(true, 40)` | `true` | Within extended summer range (`25 - 45`) |

---

## Important Rules

* The method must be declared as `public static`.
* Do **not** add a `main` method to your solution code.


## solution 

```java

public class PlayingCat {
    // write code here
    public static boolean isCatPlaying(boolean isSummer, int temperature){

        return isSummer ? temperature >= 25 && temperature <= 45 : temperature >= 25 && temperature <= 35;
    }

}


```