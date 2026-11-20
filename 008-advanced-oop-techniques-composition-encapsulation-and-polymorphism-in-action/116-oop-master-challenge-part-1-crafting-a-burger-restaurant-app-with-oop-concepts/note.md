## 116 OOP Master Challenge, Part 1: Crafting a Burger Restaurant App with OOP Concepts


### the diagram 

```mermaid

classDiagram
    class MealOrder {
        side:Item
        drink:Item
        bruger:Burger
        
        addToppings()
        setDrinkSize()
        printItemizedList()
        printTotal()
        
    }
    
    class Item {
        name:String
        type:String
        price:double 
        size:String 
        
        betBasePrice():double
        getAdjustedPrice():double
        printItem();
    }
    
    class Burger {
        extra1:Item
        extra2:Item
        extra3:Item
        
        addToppings() 
    }
    
    MealOrder *-- Item
    MealOrder *-- Burger
    
    Item <|-- Burger 
```