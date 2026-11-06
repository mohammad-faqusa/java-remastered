## Coding Exercise 031: Person Class and Age Validation

JAVA MASTERCLASS • CODING CHALLENGE

# 👤 Person Class and Age Validation

Classes • Instance Variables • Getters & Setters • Validation • Strings

## 🎯 Challenge Description

Write a class with the name `Person`.

The class needs three fields (instance variables) with the names `firstName`, `lastName` of type `String`, and `age` of type `int`.

CLASS STRUCTURE

```
public class Person {
    private String firstName;
    private String lastName;
    private int age;
}
```

## 1. Instance Variables

| Field Name  | Data Type |
| ----------- | --------- |
| `firstName` | `String`  |
| `lastName`  | `String`  |
| `age`       | `int`     |

## 2. Required Instance Methods

Write the following 8 instance methods:

### 🔹 Getters

1\. `getFirstName()`

- Without any parameters.
- Needs to return the value of the `firstName` field.

2\. `getLastName()`

- Without any parameters.
- Needs to return the value of the `lastName` field.

3\. `getAge()`

- Without any parameters.
- Needs to return the value of the `age` field.

### 🔹 Setters

4\. `setFirstName(String)`

- With one parameter of type `String`.
- Needs to set the value of the `firstName` field.

5\. `setLastName(String)`

- With one parameter of type `String`.
- Needs to set the value of the `lastName` field.

6\. `setAge(int)`

- With one parameter of type `int`.
- Needs to set the value of the `age` field.
- If the parameter is less than `0` or greater than `100`, it needs to set the `age` field value to `0`.

### 🔹 Additional Methods

7\. `isTeen()`

Without any parameters, it needs to return `true` if the value of the `age` field is greater than `12` and less than `20`. Otherwise, return `false`.

8\. `getFullName()`

Without any parameters, it needs to return the full name of the person.

- In case both `firstName` and `lastName` fields are empty Strings, return an empty String.
- In case `lastName` is an empty String, return `firstName`.
- In case `firstName` is an empty String, return `lastName`.

## 💡 String Validation Tip

To check if a String is empty, use the method `isEmpty` from the `String` class.

For example:

```
firstName.isEmpty()
```

Returns `true` if the String is empty or, in other words, when the String does not contain any characters.

## 🧪 Test Example

### 💻 Test Code

```
Person person = new Person();

person.setFirstName("");   // firstName is set to empty string
person.setLastName("");    // lastName is set to empty string
person.setAge(10);

System.out.println("fullName= " + person.getFullName());
System.out.println("teen= " + person.isTeen());

person.setFirstName("John");    // firstName is set to John
person.setAge(18);

System.out.println("fullName= " + person.getFullName());
System.out.println("teen= " + person.isTeen());

person.setLastName("Smith");    // lastName is set to Smith

System.out.println("fullName= " + person.getFullName());
```

### ✅ Expected Output

OUTPUT

```
fullName=
teen= false
fullName= John
teen= true
fullName= John Smith
```

## 📌 Important Notes

NOTE 1: All methods should be defined as `public` NOT `public static`.

NOTE 2: In total, you have to write 8 methods.

NOTE 3: Do not add the `main` method to the solution code.



## solution 

```java

public class Person {


    private String firstName;
    private String lastName;
    private int age;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age < 0 || age > 100) this.age = 0; 
        else 
        this.age = age; 
    }
    
    public boolean isTeen() {
        if(age > 12 && age < 20) return true; 
        
        return false; 
    }
    
    public String getFullName() {
        

        return (firstName + " " + lastName).trim();
    }
}



```