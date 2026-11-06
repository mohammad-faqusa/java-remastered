## Coding Exercise 034: Carpet Cost Calculator Class

JAVA MASTERCLASS • CODING CHALLENGE

# 🏠 Carpet Cost Calculator Class

Classes • Constructors • Instance Variables • Object Composition

## 🎯 Challenge Description

The Carpet Company has asked you to write an application that calculates the price of carpeting for rectangular rooms.

To calculate the price, you multiply the area of the floor (width times length) by the price per square meter of carpet.

For example, the area of a floor that is 12 meters long and 10 meters wide is 120 square meters. To cover the floor with a carpet that costs $8 per square meter would cost $960.

CARPET COST CALCULATION

\\[ \text{Area}=\text{Width}\times\text{Length} \\]

\\[ \text{Total Cost}=\text{Area}\times\text{Cost per m}^2 \\]

Example: 12 × 10 × $8

## $960

## 1. Floor Class

Class Name: `Floor`

Write a class with the name `Floor`.

The class needs two fields (instance variables) with names `width` and `length` of type `double`.

### 📥 Instance Variables

| Field Name | Data Type |
| ---------- | --------- |
| `width`    | `double`  |
| `length`   | `double`  |

### 🔹 Constructor

The class needs to have one constructor with parameters `width` and `length` of type `double`, and it needs to initialize the fields.

CONSTRUCTOR SIGNATURE

```
Floor(double width, double length)
```

### ⚠️ Validation Rules

If the `width` parameter is less than `0`, set the `width` field value to `0`.

If the `length` parameter is less than `0`, set the `length` field value to `0`.

### 🔹 Required Instance Method

`getArea()`

- Without any parameters.
- Needs to return the calculated area (`width * length`).

## 2. Carpet Class

Class Name: `Carpet`

Write a class with the name `Carpet`.

The class needs one field (instance variable) with the name `cost` of type `double`.

### 📥 Instance Variable

| Field Name | Data Type |
| ---------- | --------- |
| `cost`     | `double`  |

### 🔹 Constructor

The class needs to have one constructor with parameter `cost` of type `double`, and it needs to initialize the field.

CONSTRUCTOR SIGNATURE

```
Carpet(double cost)
```

### ⚠️ Validation Rule

If the `cost` parameter is less than `0`, set the `cost` field value to `0`.

### 🔹 Required Instance Method

`getCost()`

- Without any parameters.
- Needs to return the value of the `cost` field.

## 3. Calculator Class

Class Name: `Calculator`

Write a class with the name `Calculator`.

The class needs two fields (instance variables) with names `floor` of type `Floor` and `carpet` of type `Carpet`.

### 📥 Instance Variables

| Field Name | Data Type |
| ---------- | --------- |
| `floor`    | `Floor`   |
| `carpet`   | `Carpet`  |

### 🔹 Constructor

The class needs to have one constructor with parameters `floor` of type `Floor` and `carpet` of type `Carpet`, and it needs to initialize the fields.

CONSTRUCTOR SIGNATURE

```
Calculator(Floor floor, Carpet carpet)
```

### 🔹 Required Instance Method

`getTotalCost()`

- Without any parameters.
- Needs to return the calculated total cost to cover the floor with a carpet.

## 🧪 Test Example

### 💻 Test Code

```
Carpet carpet = new Carpet(3.5);
Floor floor = new Floor(2.75, 4.0);
Calculator calculator = new Calculator(floor, carpet);

System.out.println("total= " + calculator.getTotalCost());

carpet = new Carpet(1.5);
floor = new Floor(5.4, 4.5);
calculator = new Calculator(floor, carpet);

System.out.println("total= " + calculator.getTotalCost());
```

### ✅ Expected Output

OUTPUT

```
total= 38.5
total= 36.45
```

## 📌 Important Notes

NOTE 1: All methods should be defined as `public` NOT `public static`.

NOTE 2: In total, you have to write 3 classes.

NOTE 3: Make sure to put each class in its own file. See tabs to the left.

NOTE 4: Do not add a `main` method to the solution code.


```java

public class Floor {

    private double width;
    private double length;

    public Floor(double width, double length) {
        this.width = width < 0 ? 0 : width;
        this.length = length < 0 ? 0 : length;
    }

    public double getArea() {
        return width * length;
    }
}


public class Carpet {

    private double cost;

    public Carpet(double cost) {
        this.cost = Math.max(0, cost);
    }

    public double getCost() {
        return cost;
    }
}


public class Calculator {

    private Floor floor;
    private Carpet carpet;

    public Calculator(Floor floor, Carpet carpet) {
        this.floor = floor;
        this.carpet = carpet;
    }

    public double getTotalCost() {
        return floor.getArea() * carpet.getCost();
    }


}

```