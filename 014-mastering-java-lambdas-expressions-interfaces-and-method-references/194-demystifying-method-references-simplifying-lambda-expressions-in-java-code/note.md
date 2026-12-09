## 194 Demystifying Method References: Simplifying Lambda Expressions in Java Code

### what is method reference 


```jshelllanguage

list.forEach(System.out::println); // this is method reference 


```

```jshelllanguage

        list.forEach(MainTaskChallenge::localPrint);


    public static void localPrint(String s) {
        System.out.println(s);
    }
```

- methods which can be used as method references are based on the context of lambda expression 
- is dependent on target interfaces method 
- you can reference an instance method from either an instance external to the expression, or an instance passed as one of the arguments 
- we can reference a constructor by using a new 
- method reference exists to increase the readability 


