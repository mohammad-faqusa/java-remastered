## 047 Practical If-Then-Else Challenge For Java Flow Control

### the code blocks for more detail

#### if then statement , and its code block

### steps

- create new project : IfCodeBlock

```java
public class Main {

    static void main() {
        boolean gameOver = true;
        int score = 5000;
        int levelCompleted = 5;
        int bonus = 100;

        if (score == 5000) {
            System.out.println("Your score was 5000");
        } else {
            // code block will execute only if the condition in false 
        }

        if (score <= 5000) {
            System.out.println("your score was less than or equal to 5000");
        } else {
            // code block will execute only if the condition in false 
            System.out.println("Got here");
        }

        if (score <= 5000 && score > 1000) {
            System.out.println("your score was less than or equal to 5000 and score > 1000");
        } else if (score < 1000) {
            System.out.println("your score is less than 1000");
        } else {
            // code block will execute only if the condition in false 
            System.out.println("Got here");
        }


    }
}
```

### if with an else block

```jshelllanguage

    if (score < 5000) {
        System.out.println("your score is less than 5000");
    } else {
        // code block will execute only if the condition in false 
        System.out.println("Got here");
    }
```

### if with an else if and else block

```jshelllanguage

    if (score <= 5000 && score > 1000) {
        System.out.println("your score was less than or equal to 5000 and score > 1000");
    } else if (score < 1000) {
        System.out.println("your score is less than 1000");
    } else {
        // code block will execute only if the condition in false 
        System.out.println("Got here");
    }
```

### challenge 

- create new class, copy paste main class, to MainChallenge 


```java
public class MainChallenge {
    static void main() {
        boolean gameOver = true;
        int score = 5000;
        int levelCompleted = 5;
        int bonus = 100;
        
        int finalScore = score; 
        
        if (gameOver) {
            finalScore += (levelCompleted * bonus);
            System.out.println("Your final score was " + finalScore) ;
        }
    }
}
```

#### if then else challenge 
- set tehe exisint score varaible to 10,000 
- set levelcomplteed to 8 
- bonus = 200 
- if gameOver true, then perform the same calculation and print 


```java
public class MainChallenge {
    static void main() {
        boolean gameOver = true;
        int score = 10000;
        int levelCompleted = 8;
        int bonus = 200;
        
        int finalScore = score; 
        
        if (gameOver) {
            finalScore += (levelCompleted * bonus);
            System.out.println("Your final score was " + finalScore) ;
        }
    }
}
```