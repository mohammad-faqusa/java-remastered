## 106 Hands-On Smart Kitchen Challenge: Modeling IoT Appliances with Composition

### smart kitchen 

```mermaid

classDiagram
    class SmartKitchen {
        brewMaster:CoffeeMaker
        dishWasher:DishWasher
        iceBox:Refrigerator
        
        addWater()
        pourMilk()
        loadDishwasher()
        setKitchesState(boolean, boolean, boolean)
        doKitchenWork()
        
    }
    
    class Refrigerator {
        hasWorkToDo:boolean
        orderFood()
    }
    
    class DishWasher {
        hasWorkToDo:boolean
        doDishes()
    }
    
    class CoffeeMaker{
        hasWorkToDo:boolean
        brewCoffee() 
    }
    
    SmartKitchen *-- Refrigerator
    SmartKitchen *-- DishWasher
    SmartKitchen *-- CoffeeMaker
```