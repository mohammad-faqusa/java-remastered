## Coding Exercise 035: Complex Number Operations

JAVA MASTERCLASS • CODING CHALLENGE

# 🧮 Complex Number Operations

Classes • Constructors • Method Overloading • Instance Methods • Complex Numbers

## 🎯 Challenge Description

A complex number is a number that can be expressed in the form a + bi, where a and b are real numbers, and i is a solution of the equation:

\\[ x^2=-1 \\]

Because no real number satisfies this equation, i is called an imaginary number.

For the complex number a + bi:

# a + bi

COMPLEX NUMBER

# a

Real Part

# b

Imaginary Part

To add or subtract two complex numbers, just add or subtract the corresponding real and imaginary parts.

### 💡 Examples

Example 1 — Addition

\\[ (5+3i)+(4+2i)=9+5i \\]

Example 2 — Addition

\\[ (3+i)+(-1+2i)=2+3i \\]

## 1. ComplexNumber Class

Class Name: `ComplexNumber`

Write a class with the name `ComplexNumber`.

The class needs two fields (instance variables) with names `real` and `imaginary` of type `double`. It represents the Complex Number.

### 📥 Instance Variables

| Field Name  | Data Type |
| ----------- | --------- |
| `real`      | `double`  |
| `imaginary` | `double`  |

### 🔹 Constructor

The class needs to have one constructor.

The constructor has parameters `real` and `imaginary` of type `double`, and it needs to initialize the fields.

CONSTRUCTOR SIGNATURE

```
ComplexNumber(double real, double imaginary)
```

## 2. Required Instance Methods

Write the following 6 instance methods:

### 🔹 Getters

1\. `getReal()`

- Without any parameters.
- Needs to return the value of the `real` field.

2\. `getImaginary()`

- Without any parameters.
- Needs to return the value of the `imaginary` field.

### 🔹 Addition Methods — Method Overloading

3\. `add(double real, double imaginary)`

- With two parameters `real` and `imaginary` of type `double`.
- Needs to add parameters to fields.
- In other words, it needs to do a complex number add operation as described above.

4\. `add(ComplexNumber)`

- With one parameter of type `ComplexNumber`.
- Needs to add the `ComplexNumber` parameter to the corresponding instance variables.

### 🔹 Subtraction Methods — Method Overloading

5\. `subtract(double real, double imaginary)`

- With two parameters `real` and `imaginary` of type `double`.
- Needs to subtract parameters from fields.
- In other words, it needs to do a complex number subtract operation as described above.

6\. `subtract(ComplexNumber)`

- With one parameter of type `ComplexNumber`.
- Needs to subtract the other parameter from this complex number.

## 🧪 Test Example

### 💻 Test Code

```
ComplexNumber one = new ComplexNumber(1.0, 1.0);
ComplexNumber number = new ComplexNumber(2.5, -1.5);

one.add(1,1);

System.out.println("one.real= " + one.getReal());
System.out.println("one.imaginary= " + one.getImaginary());

one.subtract(number);

System.out.println("one.real= " + one.getReal());
System.out.println("one.imaginary= " + one.getImaginary());

number.subtract(one);

System.out.println("number.real= " + number.getReal());
System.out.println("number.imaginary= " + number.getImaginary());
```

### ✅ Expected Output

OUTPUT

```
one.real= 2.0
one.imaginary= 2.0
one.real= -0.5
one.imaginary= 3.5
number.real= 3.0
number.imaginary= -5.0
```

## 📌 Important Notes

NOTE 1: Try to avoid duplicated code.

NOTE 2: All methods should be defined as `public` NOT `public static`.

NOTE 3: In total, you have to write 6 methods.

NOTE 4: Do not add a `main` method to the solution code.


## solution 

```java

public class ComplexNumber {

    private double real;
    private double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    public void add(double real, double imaginary) {
        this.real+=real;
        this.imaginary+=imaginary; 
    }
    
    public void add (ComplexNumber number) {
        real+=number.real; 
        imaginary+=number.imaginary; 
    }
    
    public void subtract(double real, double imaginary) {
        this.real-=real; 
        this.imaginary-=imaginary; 
        
    }
    
    public void subtract(ComplexNumber number) {
        subtract(number.real, number.imaginary);
    }
}


```