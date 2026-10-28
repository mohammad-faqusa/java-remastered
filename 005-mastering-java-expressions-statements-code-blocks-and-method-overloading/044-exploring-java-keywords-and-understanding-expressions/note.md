## 044 Exploring Java Keywords And Understanding Expressions

### java keywords

https://docs.oracle.com/javase/tutorial/java/nutsandbolts/_keywords.html

### create new project

- name : KeywordsAndExpressions
- create class Main

```java
public class Main {
    static void main(String[] args) {
//        int int = 5; // int is not used for naming variables, it is keyword

        double kilometers = (100 * 1.609344);


        int health = 100;

        int highScore = 1001;

        if (health < 25 && highScore > 1000) {
            highScore = highScore - 1000;
        }
    }
}
```

### java code units

- expression : an expression computes to a single value
- statements are stand alone units of work
- block : zero or one or more statements , grouped in someway to achieve a single goal

### the expression challenge

```jshelllanguage
    int health = 100;

    int highScore = 1001;

    if (health < 25 && highScore > 1000) {
        highScore = highScore - 1000;
    }

```
