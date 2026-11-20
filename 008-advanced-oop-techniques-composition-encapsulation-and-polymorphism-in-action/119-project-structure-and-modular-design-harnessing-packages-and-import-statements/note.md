## 119 Project Structure and Modular Design: Harnessing Packages and Import Statements

```mermaid

classDiagram
    class Item {
        
        name:String
        type:String
        price:double
        size:String 
        
        Item(String type, String name, double price)
        
        getName():String 
        getBasePrice():double 
        getAdjustedPrice():double
        setSize(String size); 
        
        static printItem(String name, int price)
        printItem()
        
        
    }
    
    Item <|-- Burger
    
    class Burger {
        extra1:Item
        extra2:Item
        extra3:Item
        
        Burger(String name, double price)
        
        getName():String 
        getAdjustedPrice():double 
        
        printItemizedList()
        
        printItem()
        
    }
    
    
```