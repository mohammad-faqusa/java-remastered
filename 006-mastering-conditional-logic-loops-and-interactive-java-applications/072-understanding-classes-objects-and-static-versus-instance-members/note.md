## 072 Understanding Classes, Objects, And Static Versus Instance Members

### class components :

- attributes : are another way to store data in the class
- static methods on the wrapper classes
- we will see special class for input

### a class

- can be described as :
    - cutomer data type
    - a special code block that contains methods
- a class is a template for creating objects

### an object

- an instance of a particular calss

### a class and objects

- you create an object by intantiating a class
- no limit for the nubmer of objecst to create

### Declaring and intnitating a new object from a class

- the most common way to create an object is to use **new** keyword
- looking at the String, it is actually a class, but becasue it hold a special place in java, we can create it simply
  like

```jshelllanguage

    String s = "hello" 
```

- but we could also use new :

```jshelllanguage

    String s = new String("hello"); 
```

### static and instance fields

| static field                                                                   | instance field                                                           | 
|--------------------------------------------------------------------------------|--------------------------------------------------------------------------|
| required static keyword                                                        | omits static keyword                                                     |
| value of the field is stored in speicial memory locaiton and only in one place | is not allocated any memory and has no vlaue until the object is created |
| value is accessed by ClassName.fieldname                                       | accessed by ObjectVariable.fieldname                                     |
|example <br/> Integer.parseInt("123")|example : "hello".toUpperCase();|