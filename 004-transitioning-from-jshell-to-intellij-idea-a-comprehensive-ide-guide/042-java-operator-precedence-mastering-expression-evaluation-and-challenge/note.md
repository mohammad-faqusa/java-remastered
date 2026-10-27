## 042 Java Operator Precedence: Mastering Expression Evaluation and Challenge

### search for

- java operators precedence table

# Associativity in Java: Left-to-Right vs. Right-to-Left

Associativity determines how operators are grouped when they have the same precedence.

There are two types:

1. Left-to-Right Associativity: Group operators starting from the left.
2. Right-to-Left Associativity: Group operators starting from the right.

## 1. Left-to-Right Associativity

Consider this expression:

```
int result = 20 / 5 * 2;
```

Both `/` and `*` have the same precedence.

Since these operators are left-associative, Java groups them from left to right.

Left-to-right grouping

```
(20 / 5) * 2
= 4 * 2
= 8
```

Another example:

```
int result = 10 - 5 - 2;
```

Java interprets this as:

```
int result = (10 - 5) - 2; // 3
```

Not:

```
int result = 10 - (5 - 2); // 7
```

## 2. Right-to-Left Associativity

Assignment operators (`=`, `+=`, `-=`, etc.) are right-associative.

Consider:

```
int a, b, c;

a = b = c = 10;
```

Right-to-left grouping

```
a = (b = (c = 10));
```

Java assigns `10` to `c`, then `b`, then `a`.

All variables end up containing `10`.

## 3. Important: Associativity Is NOT Evaluation Order

This distinction is particularly important in Java.

Associativity controls how an expression is grouped, not necessarily the order in which its operands are evaluated.

For example:

```
int result = first() + second() * third();
```

Multiplication has higher precedence, so the expression is grouped as:

```
int result = first() + (second() * third());
```

But Java evaluates the method calls in this order:

1. `first()`
2. `second()`
3. `third()`

Java evaluates operands from left to right, even though multiplication has higher precedence.

## 4. Quick Comparison

| Property         | Left-to-Right           | Right-to-Left                 |
|------------------|-------------------------|-------------------------------|
| Grouping         | From left               | From right                    |
| Example          | `20 / 5 * 2`            | `a = b = 10`                  |
| Interpretation   | `(20 / 5) * 2`          | `a = (b = 10)`                |
| Common operators | `+`, `-`, `*`, `/`, `%` | `=`, `+=`, `-=`, ternary `?:` |

## 5. Test Your Understanding

What is the output of this Java code?

```
int result = 100 / 10 / 2;
System.out.println(result);
```

A. 20

B. 5

C. 50

D. Compilation error

Correct!

Both division operators have the same precedence and are left-associative:

`(100 / 10) / 2 = 10 / 2 = 5`

The rule to remember: Precedence decides which operators bind more tightly. Associativity decides how operators of equal
precedence are grouped.

### challenge

- create aa double var eiwht value of 20
- create a second var with 80d
- add both numbers together then mutliply by 100
- use reminder operator , what is the remainder fro m40
- create boolean var that assigns value true if the remainder 0 else false
- output the booelan var to see the output
- write if then statement to display the message 'got some remainder '

```jshelllanguage

    public class FirstClass {
        public static void main(String[] args) {

            double first = 20, second = 80;

            boolean isComplete = (first + second) * 100 % 40 == 0;

            System.out.println(isComplete);

            if (!isComplete) {
                System.out.println("I got some remainder");
            }
        }
    }

```