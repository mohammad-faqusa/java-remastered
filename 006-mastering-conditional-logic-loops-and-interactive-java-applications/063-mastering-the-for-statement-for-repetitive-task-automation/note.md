## 063 Mastering The for Statement For Repetitive Task Automation

### looping

- for
    - more complex, but looping at set of vlaues
- while
    - loop until specified condition is met
- do while
    - always executes at least one , until the condition become false

### the for statement

- repeatedily loop with until condition is met , but with sertain amount of iterations

```jshelllanguage
for (int i; i < 5; i++) {
    // block statements 
}
```

### instead of repeating lines :

```jshelllanguage

    System.out.println("10,000 at 2% interest = " + calculateInterest(10000, 2));
    System.out.println("10,000 at 3% interest = " + calculateInterest(10000, 3));
    System.out.println("10,000 at 4% interest = " + calculateInterest(10000, 4));
    System.out.println("10,000 at 5% interest = " + calculateInterest(10000, 5));

```

- we use for loop

```jshelllanguage


    for (double rate = 2.0; rate <= 5.0; rate++) {
        System.out.println("10000 at " + rate + " interest = " + calculateInterest(10000, rate));

    }

```

### mini chalagen

- use calculateInterest wit hthe dollar amount 100, the intereest rates between 7.5 and 10. by a quarter

```jshelllanguage
 for (double rate = 7.5; rate <= 10; rate += 0.25) {
    System.out.println("100 at " + rate + " interest = " + calculateInterest(100, rate));

}
```

### the break statement 

- transfers control out of an enclosing statement 
- usually used with if statement 

```jshelllanguage
 for (double rate = 7.5; rate <= 10; rate += 0.25) {
    System.out.println("100 at " + rate + " interest = " + calculateInterest(100, rate));
    
    if(rate == 9)
        break; 

}
```
