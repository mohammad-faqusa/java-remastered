## 054 Delving Into Method Overloading In Java

### method overloading

- when a class has multiple methods of the same name , but declared with different paramaters
- method signature : method name + parameters
    - return type is not part of signature, also the parameter name

### valid overloaded method

- unique signature

```java
public class Main {

    static void main() {


    }

    public static void doSomething(int parameterA) {

    }

    public static void doSomething(float parameterA) {

    }

    public static void doSomething(int parameterA, float parameterB) {

    }

    public static void doSomething(int parameterA, int parameterB, float parameterC) {

    }


}
```

### invalid method operators

```java
public class Main {

    static void main() {


    }

    public static void doSomething(int parameterA) {

    }

    public static void doSomething(int parameterB) {

    }

    public static int doSomething(int parameterA) {

    }

}
```

### create project

- MethodOverlaoding
- Main class

```java
public class Main {

    static void main() {

        int newScore = calculateScore("Tim", 500);
        System.out.println("new score is " + newScore);
        
        calculateScore(75); 
        calculateScore(); 
    }

    public static int calculateScore(String playerName, int score) {
        System.out.println("Player " + playerName + " score " + score + " points ");
        return score * 1000;
    }


    public static int calculateScore(int score) {
        System.out.println("Unnamed player scored" +  score " + score + " points ");
        return score * 1000;
    }
    
//    public static int calculateScore() { // changing teh return type, does not change the signature
//        System.out.println("no player name and no score");
//    }
    
    public static void calculateScore() {
        System.out.println("no player name and no score");
    }
}
```