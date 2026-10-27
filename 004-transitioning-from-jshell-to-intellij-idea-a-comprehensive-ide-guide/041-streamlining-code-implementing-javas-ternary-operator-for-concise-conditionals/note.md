## 041 Streamlining Code: Implementing Java's Ternary Operator for Concise Conditionals

### ternamy operator

- operand1 ? operand2 : operand3
    - test operand1 if true
        - if true : operand2
        - else : operand3

 ```jshelllanguage

    String makeOfCar = "Volkswegan";
    boolean isDomestic = makeOfCar == "Volkswagen" ? false : true;

    if (isDomestic) {
        System.out.println("it is domestic");
    } else {
        System.out.println("it is not domestic");
    }

```

#### another example

```jshelllanguage

    int ageOfClient = 20;

    String ageText = ageOfClient >= 18 ? "greater than 18" : "less than 18";
```