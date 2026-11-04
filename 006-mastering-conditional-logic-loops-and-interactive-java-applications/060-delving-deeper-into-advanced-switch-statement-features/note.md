## Enhanced Notes: Advanced Switch Expressions & Pattern Matching (Java 14 to 21)

### 1. Traditional vs. Enhanced Switch Syntax (Java 14+)

The enhanced switch introduces the arrow `->` syntax, replacing the traditional colon `:` and preventing accidental fall-through (no `break` needed).

* **Comma-separated cases:** `case 3, 4, 5 ->` replaces stacked cases.
* **Single-line execution:** `case 1 -> System.out.println("One");`
* **Multi-line execution (Block):** Requires `{}` to enclose the logic.

### 2. Switch Expressions (Returning Values)

When a `switch` is used as an expression (assigned to a variable or returned), every possible input **must** be handled (Exhaustiveness).

* If using the `->` syntax with a single expression, the value is implicitly returned.
* If using a `{}` block, you **must use the `yield` keyword** (not `return`) to pass the value out of the switch block.

```java
// IoT Example: Parsing Sensor Status
static String getSensorState(int statusCode) {
    return switch (statusCode) {
        case 0, 1 -> "OFFLINE";
        case 2, 3 -> "ONLINE_IDLE";
        case 4, 5 -> {
            System.out.println("Warning: High load detected");
            yield "ONLINE_ACTIVE"; // 'yield' returns the value from the block
        }
        default -> "UNKNOWN_STATE"; // Exhaustiveness requires 'default' for integers
    };
}

```

### 3. Java 21 Upgrades: Pattern Matching & Null Handling

Java 21 finalized Pattern Matching for `switch` (JEP 441), allowing you to switch on **types** (Objects, Interfaces, Records) rather than just constants (Strings, ints, enums).

* **`case null`:** You can now handle nulls directly inside the switch instead of writing an external `if (obj == null)` check.
* **Type Patterns & Guards:** You can extract the variable and add a `when` condition directly in the case label to evaluate specific object states.

```java
// Java 21 IoT Example: Handling Polymorphic Hardware Events
static String processHardwareEvent(Object event) {
    return switch (event) {
        case null -> "Error: Received null payload"; // Java 21 null handling
        case String msg when msg.contains("ERROR") -> "Text Error: " + msg; // Guard condition
        case Integer voltage -> "Analog Voltage Read: " + voltage; // Type matching
        default -> "Unrecognized hardware event";
    };
}

```

---

## The Socratic Grill: Tricky Questions

 ```java
public class Main {

    static void main() {
        
    }
    
    public int getPoerPriority(String source) {
        
        if(source == null) 
            return 0; 
        
        return swtich (source) {
            case "SOLAR", "BATTERY" -> 1; 
            case "GRID" -> 2; 
            case "GENERATOR" -> 3; 
            default -> 0; 
        }
    } 
}
```