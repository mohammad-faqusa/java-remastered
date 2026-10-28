## 048 Deep Overview Of Methods In Java For Reusable Code

### The method

- reduce code duplication
- exectued many times
- as seen in calculateScore method example

```jshelllanguage

    public static void calculateScore() {

        boolean gameOver = true;
        int score = 10000;
        int levelCompleted = 8;
        int bonus = 200;

        int finalScore = score;

        if (gameOver) {
            finalScore += (levelCompleted * bonus);
            System.out.println("Your final score was " + finalScore);
        }

    }

// public static void are keywords 
```

```java
public class MainChallenge {
    static void main() {

    }

    public static void calculateScore() {

        boolean gameOver = true;
        int score = 10000;
        int levelCompleted = 8;
        int bonus = 200;

        int finalScore = score;

        if (gameOver) {
            finalScore += (levelCompleted * bonus);
            System.out.println("Your final score was " + finalScore);
        }

    }
}
```

### executign ta method

- use the naem of the method, then the () , or pass values to () if specified ;
- calculateScore ();

### structure of method

- paremeter
    - in method decleration
- arguemnt
    - the value pass to the method when calling it

- define method with 4 parameters

```jshelllanguage

    public static void calculateScore(boolean gameOver, int score, int levelCompleted, int bonus) {
        int finalScore = score;

        if (gameOver) {
            finalScore += (levelCompleted * bonus);
            System.out.println("Your final score was " + finalScore);
        }

    }
```

- and here we call the methdo and pass the arguments 
- you can't pass partial arguments unless they initialized in the parameters by default 

```jshelllanguage

calculateScore(true, 800, 5, 100); 

```