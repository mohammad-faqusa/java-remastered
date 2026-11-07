## 094 Unveiling java.lang.Object in Java

### java.lang.Object 
- every class you create in java, actually extends from a special java class 
- the class is named `Object`, and it is in java.lang package 

### practice
- create project `TheObjectClass`

```mermaid

classDiagram
    class Object {
        
        clone()
        equals(obj:Object): boolean
        hashCode(): int 
        toString(): String 
    }
    
    Object <|-- Main 
    Object <|-- String 
    
    class String {
        
        charAt(int index):char
        equals(Object obj):boolean
        toString():String 
        static valueOf(Object obj):String 
    }
    
    class Main {
        
        static main() 
    }
```

### there to many method to overridee in Object 
- and in next lecture we show hoe 

```java

public class Main extends Object {

    public static void main(String[] args) {

        Student max = new Student("Mohammad" , 24) ;
        System.out.println(max);

        PrimarySchoolStudent jimmy = new PrimarySchoolStudent("Jimmy", 8 , "Carole") ;
        System.out.println(jimmy);


    }
}

class PrimarySchoolStudent extends  Student  {

    private String parentName;

    PrimarySchoolStudent(String name, int age , String parentName) {

        super(name, age) ;
        this.parentName = parentName ;
    }

    @Override
    public String toString() {
        return "PrimarySchoolStudent{" +
                "parentName='" + parentName + '\'' +
                "} " + super.toString();
    }
}


```