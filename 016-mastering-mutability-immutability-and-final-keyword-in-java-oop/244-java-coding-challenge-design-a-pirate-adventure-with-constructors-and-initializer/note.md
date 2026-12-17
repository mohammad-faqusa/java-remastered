## 244 Java Coding Challenge: Design a Pirate Adventure with Constructors & Initializer

### the initizlizer challenge , Private invasion game 
- PirateGame should extend game class 
- it hsoudl have pirate calss that implements player 
- your game should have different levels 
  - each level should have a list of towns 
- enum for weapon optiosn 
  - two fields 
    - Hit points 
    - Level 
- use an enum constructor to set this up 
- think how to use static or instance initializers 

```mermaid

classDiagram
    
    class Game {
        
        getName: String 
        players : List<Player> 
    }
    
    class PirateGame {
        
        static levelMap: List<List<String>> 
        players: List<Player> 
    }
    
    class Pirate {
        
        gameData: Map<String, Integer> 
        name: String 
        townsVisited: Set<Town> 
        currentWeapon: Weapon 
        
    }
    
    class Weapon {
        minLevel: int 
        hitPoints: int
    }
    
    PirateGame --|> Game 
    PirateGame *-- Pirate 
```