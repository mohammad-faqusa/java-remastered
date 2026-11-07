## 095 Inheritance Challenge - Designing a Worker Hierarchy


### Inheritance challenge 

```mermaid

classDiagram
    class Worker {
        
        -name:String
        -birthDate:String
        -endDate:String
        
        +getAge():int
        +collectPay():double
        +terminate(String endDate)
    }
    
    Worker <|-- Employee 
    
    class Employee {
        
        -employeeId:long
        -hireDate:String
    }
    
    Employee <|-- SalariedEmployee 
    Employee <|-- HourlyEmployee 
    
    class SalariedEmployee {
        
        -annualSalary:double
        -isRetired:boolean
        
        retire() 
    }
    
    class HourlyEmployee {
        
        hourPayRate:double
        getDoublePay()
    }
```

### challenge 
- create classes as show, attributes and methods 
- in main method create SalariedEmployee, and HourlyEmployee 
- 