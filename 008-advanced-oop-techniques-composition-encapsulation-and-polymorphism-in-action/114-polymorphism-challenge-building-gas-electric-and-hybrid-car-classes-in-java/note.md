## 114 Polymorphism Challenge: Building Gas, Electric, and Hybrid Car Classes in Java

```mermaid

classDiagram
    class Car {
        description: String
        startEngine()
        drive()
        protected runEngine()
    }

    class GasPoweredCar {
        angKmPerLitre: double
        cylinders: int
    }

    class ElectricCar {
        avgKmPerCharge:double 
        batterySize:int
    }
    
    class HybridCar {
        avgKmPerLitre:double 
        batterySize:int 
        cylinders:int 
    }
    
    Car <|-- GasPoweredCar
    Car <|-- ElectricCar
    Car <|-- HybridCar
```