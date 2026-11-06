## Coding Exercise 030: Sum Calculator Implementation

JAVA MASTERCLASS • CODING CHALLENGE

# 🧮 Sum Calculator Implementation

Classes • Instance Variables • Getters & Setters • Instance Methods

## 🎯 Challenge Description

Write a class with the name `SimpleCalculator`.

The class needs two fields (instance variables) with names `firstNumber` and `secondNumber`, both of type `double`.

CLASS STRUCTURE

```
public class SimpleCalculator {
    private double firstNumber;
    private double secondNumber;
}
```

## 1. Instance Variables

| Field Name     | Data Type |
| -------------- | --------- |
| `firstNumber`  | `double`  |
| `secondNumber` | `double`  |

## 2. Required Instance Methods

Write the following 8 instance methods:

### 🔹 Getters

1\. `getFirstNumber()`

- Without any parameters.
- Needs to return the value of the `firstNumber` field.

2\. `getSecondNumber()`

- Without any parameters.
- Needs to return the value of the `secondNumber` field.

### 🔹 Setters

3\. `setFirstNumber(double)`

- With one parameter of type `double`.
- Needs to set the value of the `firstNumber` field.

4\. `setSecondNumber(double)`

- With one parameter of type `double`.
- Needs to set the value of the `secondNumber` field.

### 🔹 Arithmetic Methods

5\. `getAdditionResult()`

Without any parameters, it needs to return the result of adding the field values of `firstNumber` and `secondNumber`.

6\. `getSubtractionResult()`

Without any parameters, it needs to return the result of subtracting the field values of `secondNumber` from `firstNumber`.

7\. `getMultiplicationResult()`

Without any parameters, it needs to return the result of multiplying the field values of `firstNumber` and `secondNumber`.

8\. `getDivisionResult()`

Without any parameters, it needs to return the result of dividing the field values of `firstNumber` by `secondNumber`.

In case the value of `secondNumber` is `0`, then return `0`.

## 🧪 Test Example

### 💻 Test Code

```
SimpleCalculator calculator = new SimpleCalculator();

calculator.setFirstNumber(5.0);
calculator.setSecondNumber(4);

System.out.println("add= " + calculator.getAdditionResult());
System.out.println("subtract= " + calculator.getSubtractionResult());

calculator.setFirstNumber(5.25);
calculator.setSecondNumber(0);

System.out.println("multiply= " + calculator.getMultiplicationResult());
System.out.println("divide= " + calculator.getDivisionResult());
```

### ✅ Expected Output

OUTPUT

```
add= 9.0
subtract= 1.0
multiply= 0.0
divide= 0.0
```

## 💡 Tips

TIP 1: `add= 9.0` is printed because 5.0 + 4 = 9.0.

TIP 2: `subtract= 1.0` is printed because 5.0 - 4 = 1.0.

TIP 3: `multiply= 0.0` is printed because 5.25 \* 0 = 0.0.

TIP 4: `divide= 0.0` is printed because `secondNumber` is set to `0`.

## 📌 Important Notes

NOTE 1: All methods should be defined as `public` NOT `public static`.

NOTE 2: In total, you have to write 8 methods.

NOTE 3: Do not add the `main` method to the solution code.

## solution 

```java

public class SimpleCalculator {
    // write code here
    
    private double firstNumber;
    private double secondNumber; 
    
    
    public double getFirstNumber() {
        
        return firstNumber; 
    }
    
    public double getSecondNumber() {
        
        return secondNumber; 
    }
    
    public void setFirstNumber(double number) {
        firstNumber = number; 
    }
    
    public void setSecondNumber(double number) {
        secondNumber = number; 
    }
    
    public double getAdditionResult() {
        return firstNumber + secondNumber; 
    }
    
    public double getSubtractionResult() {
        return firstNumber - secondNumber; 
    }
    
    public double getMultiplicationResult() {
        return firstNumber * secondNumber; 
    }
    
    public double getDivisionResult() {
        if (secondNumber == 0) return 0; 
        
        return firstNumber / secondNumber; 
    }
}


```