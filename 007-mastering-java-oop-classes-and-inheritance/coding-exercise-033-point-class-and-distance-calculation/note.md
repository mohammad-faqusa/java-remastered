## Coding Exercise 033: Point Class and Distance Calculation



JAVA MASTERCLASS • CODING CHALLENGE

# 📐 Point Class and Distance Calculation

Classes • Constructors • Method Overloading • Distance Formula

## 🎯 Challenge Description

You have to represent a point in 2D space.

Write a class with the name `Point`.

The class needs two fields (instance variables) with names `x` and `y` of type `int`.

## 1. Instance Variables

| Field Name | Data Type |
| ---------- | --------- |
| `x`        | `int`     |
| `y`        | `int`     |

## 2. Constructors

The class needs to have two constructors.

Constructor 1 — No-Arg Constructor

The first constructor does not have any parameters (no-arg constructor).

```
Point()
```

Constructor 2 — Parameterized Constructor

The second constructor has parameters `x` and `y` of type `int`, and it needs to initialize the fields.

```
Point(int x, int y)
```

## 3. Required Instance Methods

Write the following 7 instance methods:

### 🔹 Getters

1\. `getX()`

- Without any parameters.
- Needs to return the value of the `x` field.

2\. `getY()`

- Without any parameters.
- Needs to return the value of the `y` field.

### 🔹 Setters

3\. `setX(int)`

- With one parameter of type `int`.
- Needs to set the value of the `x` field.

4\. `setY(int)`

- With one parameter of type `int`.
- Needs to set the value of the `y` field.

### 🔹 Distance Methods — Method Overloading

5\. `distance()`

- Without any parameters.
- Needs to return the distance between this `Point` and `Point (0, 0)` as a `double`.

6\. `distance(Point)`

- With a parameter of type `Point`.
- Needs to return the distance between this `Point` and the parameter Point as a `double`.

7\. `distance(int x, int y)`

- With two parameters `x` and `y`, both of type `int`.
- Needs to return the distance between this `Point` and `Point (x, y)` as a `double`.

## 📏 How to Find the Distance Between Two Points?

To find a distance between points A(xA, yA) and B(xB, yB), we use the formula:

DISTANCE FORMULA

\\[ d(A,B)=\sqrt{(x_B-x_A)^2+(y_B-y_A)^2} \\]

Where √ represents the square root.

Distance between two points in 2D space

## 🧪 Test Example

### 💻 Test Code

```
Point first = new Point(6, 5);
Point second = new Point(3, 1);

System.out.println("distance(0,0)= " + first.distance());
System.out.println("distance(second)= " + first.distance(second));
System.out.println("distance(2,2)= " + first.distance(2, 2));

Point point = new Point();

System.out.println("distance()= " + point.distance());
```

### ✅ Expected Output

OUTPUT

```
distance(0,0)= 7.810249675906654
distance(second)= 5.0
distance(2,2)= 5.0
distance()= 0.0
```

## 📌 Important Notes

NOTE 1: Use `Math.sqrt` to calculate the square root √.

NOTE 2: Try to avoid duplicated code.

NOTE 3: All methods should be defined as `public` NOT `public static`.

NOTE 4: In total, you have to write 7 methods.

NOTE 5: Do not add a `main` method to the solution code.

## solution 

```java

public class Point {
    
    private int x; 
    private int y;

    public Point() {
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
    
    public double distance() {
        return Math.sqrt(x * x + y * y); 
    }
    
    public double distance(Point p) {
        return distance(p.getX(), p.getY()); 
    }
    
    public double distance(int x, int y) {
        return Math.sqrt(Math.pow(this.x - x, 2) + Math.pow(this.y - y , 2));
    }
}


```