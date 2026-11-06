## 090 Java Records: The Modern POJO Approach

### The Pojo vs. The Record 

### record 
- introduced in jdk 14 
- its purpose 
  - to replace the blueprint of POJO but to be more restrictive 

### the record typo 
- special class contains data that's not meant to be altered 
- seeks to achieve immutability for the data in its members 
- contains only most fundametnal methods 
  - consturctors and accessor s
- Best of all, you, the developer don't have to write or generate any of this code 


### create a record 
- write click in src of the project 
- create class 
- select record 


```java

public record LPAStudent(String id, String name, String dataOfBirth, String classList) {
}


```

- creating its object in main : 


```java

public class Main {

    static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            LPAStudent s = new LPAStudent("345345" + i ,
                    switch(i) {
                        case 0 -> "mohammad";
                        case 1 -> "ahmad";
                        case 2 -> "ali";
                        case 3 -> "ehsan";
                        case 4 -> "loay";
                        default -> "anonymous";
                    },
                    "05/11/1985",
                    "Java MasterClass");

            System.out.println(s);
        }
    }
}


```

### implicit or generated code that java provides 
- the record header is the parameters of the Record class 
  - record components, comma delimited list of components 
- for each component in the header java generates : 
  - a field with  the same name and declared type as the record component 
  - the field is declared private and final 
  - the field is sometimes referred to as a component field 

- java generators
  - toString 
    - print out each attribute into formatted string 
  -  in addition to creating private final fields, java generate public accessors method for each component 
    - this method has the same name and type of the component , but doesnt have special prefix like **get** 

### why record is immutable 
- protect data from unintended mutations 

### POJO vs REcord 
- if want to modify : use POJO , you can use the code generation options 
- but if reading a whole lot of records from a database or file source and simply passing this data around, then the record is a big improvement 

### Java's new type , the record 
- talk more about the final keyword and immutability 

