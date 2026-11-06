## 089 POJOs: Plain Old Java Objects

- is a class that generally only has instance fields
- its used to house data and pass data between functional classes
- usually has no other, or very few methods, other than getters and setters for the instance
- many databases uses POJO

### Example of POJO

- POJO is called bean or JavaBean
- JavaBean is also a POJO with some extra rules
- POJO sometimes is called **entity** because it merrors the database entities
- anotther acronym : DTO for Data Transfer Object
    - description of an object that can be modeled as just data

### support for POJO creation

- there are many generation tools that convert a data model into POJO's or JavaBeans
- you have similar tools in intillij

### steps

- create a project `RecordProject`

```java

public class Student {

    private String id;
    private String name;
    private String dateOfBirth;
    private String classList;

    public Student(String id, String name, String dateOfBirth, String classList) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.classList = classList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClassList() {
        return classList;
    }

    public void setClassList(String classList) {
        this.classList = classList;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", classList='" + classList + '\'' +
                '}';
    }
}

```

- the override annotation
    - annotation
        - are type of meta data
        - is a way to formally describe additional information aobut our code
        - Annotations are more structured and have mroe meaning thatn comments
        - because they can be used by the compiler or other types of pre-processing functions , to get information about
          the code
- overriden method
    - is not the same as overloaded method
    - is a special method that another class can implement when using the same signature of current class method
        - usually in inheritance

```java

public class Main {

    static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            Student s = new Student("345345" + i,
                    switch (i) {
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

- generate the setters and getters for the fields 
