## 192 Hands-On Practice: Lambda Mini-Challenges for Skill Reinforcement and Mastery

### mini challenge 1

- try to do the following lambda, manually

```java

Consumer<String> printTheParts = new Consumer<String>() {

    @Override
    public void accept(String sentence) {

        String[] parts = sentence.split(" ");
        for (String part : parts) {
            System.out.println(part);
        }
    }
}


```

```java

public static void main(String[] args) {

    String intro = "Hello, I am mohammad faqusa and I am a computer engineer";

    Random random = new Random();

    Consumer<String> printWordsLambda = (s) -> {
        System.out.println(s + " word ");
    };

    Arrays.asList(intro.split(" ")).forEach(printWordsLambda);

    Consumer<String> printWords = s -> {
        System.out.println(s);
    };

    printWords.accept("hello world, this is mohammad");


}
    
    
```

### mini challenge 2

```java

public static String everySecondChar(String source) {

    StringBuilder returnVal = new StringBuilder();

    for (int i = 0; i < source.length(); i++) {
        if (i % 2 == 1) {
            returnVal.append(source.charAt(i));
        }
    }
    return returnVal.toString();
}
```

#### the solution

```java

        UnaryOperator<String> everySecondChar = s -> {
            StringBuilder returnVal = new StringBuilder();

            for (int i = 0; i < s.length(); i++) {
                if (i % 2 == 1) {
                    returnVal.append(s.charAt(i));
                }
            }
            return returnVal.toString();
        };

        System.out.

        println(everySecondChar.apply("12345678"));

```

### mini challenge 4

- instead of executing the funciton directly , suppose we want to pass it to a method
- write another method called everySecondCharacter
- this method should accept a funciton, or UnaryOperator , as a parameter , and the second parameter is the input string

```jshelllanguage

public static void everySecondCharacter(UnaryOperator<String> func, String str) {
    System.out.println(func.apply(str));
}

    everySecondCharacter(everySecondChar, "12345678");

```

### mini challenge 5

- call the method we created from challenge 4
- pass a value 1234567890

```jshelllanguage

everySecondCharacter(everySecondChar, "1234567890");

```

### mini challenge 6

- lambda declared as supplier
- return string "I love java"

```jshelllanguage

   Supplier<String> loveJava = () -> "I love java";

    String iLoveJava = loveJava.get();

    System.out.println(iLoveJava);
        
```

### mini challenge 
