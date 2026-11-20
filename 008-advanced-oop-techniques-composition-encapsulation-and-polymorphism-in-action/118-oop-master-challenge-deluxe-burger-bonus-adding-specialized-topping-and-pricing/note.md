## 118 OOP Master Challenge: Deluxe Burger Bonus Adding Specialized Topping and Pricing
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
    
    class DeluxBurger {
        deluxe1:Item
        deluxe2:Item 
        addToppings()
    }
    
    Burger <|-- DeluxBurger 
    
    MealOrder *-- Item
    MealOrder *-- Burger
    
    Item <|-- Burger 
```