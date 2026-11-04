## 062 Embracing Switch Expressions With A Hands-On Coding Challenge

### traditional vs enhanced

- traditional
    - block cannot be used
- enhanced
    - aroow are used
    - code block can be used, with yield

### challenge

- create a mehtod printDayOfWeek
    - paramter : day
    - return the name of the day. 0 is sunday
- in main method, call it from 0 to 7
- bonus :
    - create another printWeekDay that uses if else, rather than switch

```java
public class Main {

    static void main() {


    }

    public static String printDayOfWeek(int day) {

        return switch (day) {
            case 0 -> "sunday";
            case 1 -> "mondey";
            case 2 -> "tusday";
            case 3 -> "wednesday";
            case 4 -> "thursday";
            case 5 -> "friday";
            case 6 -> "sat";
            default -> {
                System.out.println("not expected value in switch");
                yield "invalid day";
            }
        };
    }

    public static String printWeekDay(int day) {
        if (day == 0) {
            return "sunday";
        }
        if (day == 1)
            return "mondey";
        if (day == 2)
            return "tusday";
        if (day == 3)
            return "wednesday";
        if (day == 4)
            return "thursday";
        if (day == 5)
            return "friday";
        if (day == 6)
            return "sat";

        System.out.println("unexpected value");
        return "none of weekdays ";
    }
    
    public String getHttpResponse(int statusCode) {
        return switch (statusCode) {
            case 200, 201 -> "SUCCESS"; 
            case 400, 404 -> "CLIENT_ERROR"; 
            case 500 -> {
                System.out.println("Trigering pager...");
                yield "Server Error";
            }
        }; 
    }
}

```

```markdown
## Evaluating Switch vs. If-Else Chains — Tricky Questions & Answers Quiz

### Question 1: The Main Method Trap
If a class has `static void main() { }`, what error will the JVM throw when running from the command line, and why?
* **Your Answer:** Cannot find the main method, because it is not the same signature, the parameter should be specified for the arguments `String[] args`.
* **Verdict:** ✅ **Correct.** The JVM strictly looks for the exact signature `public static void main(String[] args)`. Without it, it treats it as a standard helper method and throws a `NoSuchMethodError`.

---

### Question 2: Variable Scope Leak
Does this traditional switch compile?
```java
public void checkSensor(int id) {
    switch (id) {
        case 1:
            String type = "TEMP";
            break;
        case 2:
            String type = "HUMIDITY"; 
            break;
    }
}

```

* **Your Answer:** No, because `type` is already defined, and it is in the scope, even if the cases are different.
* **Verdict:** ✅ **Correct.** The `{}` braces define the scope for the *entire* switch statement. `String type` leaks across cases causing a "variable already defined" compiler error. (Using the enhanced switch `case 2 -> { String type = ... }` fixes this by creating isolated local scopes).

---

### Question 3: Switch vs If-Else Restrictions

Can you write a conditional expression like `day > 0 && day < 6` inside a Java 17 `case` statement?

* **Your Answer:** Yes by using ternary operator, and this ternary operator will return 3.
* **Verdict:** ❌ **Incorrect.** In Java 17, `case` labels can only match *exact constant values*. You cannot evaluate ranges or boolean logic directly in a case statement. If you need range checking, you must use an `if-else` chain.

---

### Unassisted Build Challenge: HTTP Status Router

**Goal:** Write a switch expression returning a String based on HTTP status codes.

**Your Initial Code:**

```java
public String getHttpResponse(int statusCode) {
    return switch (statusCode) {
        case 200, 201 -> "SUCCESS"; 
        case 400, 404 -> "CLIENT_ERROR"; 
        case 500 -> {
            System.out.println("Trigering pager...");
            yield "Server Error"
        }
    }; 
}

```

**Compiler Corrections Applied:**

1. **The Semicolon Rule:** Added missing semicolon after `yield "Server Error";`.
2. **Exhaustiveness Rule:** Added the mandatory `default -> "UNKNOWN";`. Because the switch is an expression returning a value based on an `int` (which has over 4 billion possibilities), the compiler demands a default case to guarantee a return value.

```

<ElicitationsGroup message="Whenever you have them formatted, let's keep moving:">
  <Elicitation label="Drop the next batch of notes" query="Here are my notes for the next section of the Java Masterclass."/>
  <Elicitation label="Try a looping challenge" query="Give me a quick `for` loop or `while` loop challenge related to IoT data arrays before we move on."/>
</ElicitationsGroup>

```