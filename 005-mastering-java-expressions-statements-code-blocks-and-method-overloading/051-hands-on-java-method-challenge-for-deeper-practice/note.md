## 051 Hands-On Java Method Challenge For Deeper Practice

### method challenge 
- create two methods 
  - method : dsiplayHighScorePosition 
    - has two parameters , one for players name, players position in high score list 
    - should print message like "Tiem managed to get into position 2 on the high score list" 
  - method : calculateHighScorePosition 
    - one parameter s :players score 
    - should return a number between 1 and 4 
      - greater or equal 1000 , 1 
      - greater or equal 500 2 
      - greater or qual 100 3 
      - other : 4

```java
public class Main {

  static void main() {

    int highScorePosition = calculateHighScorePosition(1500);
    displayHighScorePosition("Mohammad", highScorePosition);
    
    highScorePosition = calculateHighScorePosition(600);
    displayHighScorePosition("Bob", highScorePosition);
    
    highScorePosition = calculateHighScorePosition(400);
    displayHighScorePosition("sami", highScorePosition);
    
    highScorePosition = calculateHighScorePosition(50);
    displayHighScorePosition("ali", highScorePosition);
  }

  public static void displayHighScorePosition(String playerName, int position) {
    System.out.println(playerName + " managed to get into position " + position + " on the high score list");
  }

  public static int calculateHighScorePosition(int score) {
    if (score >= 1000) return 1;
    if (score >= 500) return 2;
    if (score >= 100) return 3;
    return 4;
  }
}
```