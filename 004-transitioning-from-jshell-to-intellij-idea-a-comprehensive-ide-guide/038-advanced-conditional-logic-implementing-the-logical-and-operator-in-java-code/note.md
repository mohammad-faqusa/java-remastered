## 038 Advanced Conditional Logic: Implementing the Logical AND Operator in Java Code

```jshelllanguage
        boolean isAlian = false;

        if(isAlian == false) { //
            System.out.println("It is not alien!");
        }

        int topScore = 80;
        if(topScore > 100) {
            System.out.println("you got high score ");
        }

        if(topScore < 100) {
            System.out.println("you got lower than 100 ");
        }

        if(topScore <= 100) {
            System.out.println("you got lower than 100 ");
        }
        
        int secondTopScore = 60; 
        if(topScore > secondTopScore && topScore < 100) {
            System.out.println("greater than second top score and less than 100");
        }
```