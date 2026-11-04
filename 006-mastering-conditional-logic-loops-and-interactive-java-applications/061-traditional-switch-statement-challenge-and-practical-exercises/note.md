## 061 Traditional Switch Statement Challenge And Practical Exercises

### Traditional switch challenge

### traditional vs enhanced

- each case can't be used as expression, so break is needed.
- in enhanced: no need for break;

### swtich challenge

- NATO alphabet, to replace a character or letter with NATO's standarized word for that letter.
- add a default value, with message letter : not found

```java

public class Main {

    static void main() {

        char charValue = 'A'; 
        nato(charValue); 
        
    }

    public static void nato(char letter) {

        switch (letter) {
            case "A":
                System.out.println("Able");
                break;
            case "B":
                System.out.println("Baker");
                break;
            case "C":
                System.out.println("Chalie");
                break;
            case "D":
                System.out.println("Dog");
                break;
            case "E":
                System.out.println("Easy");
                break;
            case "F":
                System.out.println("Fox");
                break;
            case "G":
                System.out.println("George");
                break;
            case "H":
                System.out.println("How");
                break;
            case "I":
                System.out.println("Item");
                break;
            case "J":
                System.out.println("Jig");
                break;
            case "K":
                System.out.println("King");
                break;
            case "L":
                System.out.println("L");
                break;
            case "M":
                System.out.println("Mike");
                break;
            case "N":
                System.out.println("Nan");
                break;
            case "O":
                System.out.println("Oboe");
                break;
            case "P":
                System.out.println("Pater");
                break;
            case "Q":
                System.out.println("Queen");
                break;
            case "R":
                System.out.println("Roger");
                break;
            case "S":
                System.out.println("Sugar");
                break;
            case "T":
                System.out.println("Tare");
                break;
            case "U":
                System.out.println("Uncle");
                break;
            case "V":
                System.out.println("Vector");
                break;
            case "W":
                System.out.println("William");
                break;
            case "X":
                System.out.println("Xray");
                break;
            case "Y":
                System.out.println("Yoke");
                break;
            case "Z":
                System.out.println("Zebra");
                break;
            default:
                System.out.println("none of the values");
                break;

        }
    }
}
```