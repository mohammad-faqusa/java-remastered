## 242 Building a Game Console Framework with Player Input

### Creating a game console 
- will be a container to execute the scanner code, a text based gameplay 
- it'll collect username , creating player from that 
- start a while loop, display a menu of options 
- execute the game or player method, based on the selected action, and end the game if the action indicatess the game is over 

- the GameConsole is a containter of game, so it needs a type argument for game field 
- it should also have a static scanner field , 
- you should implement two methods on this class 
  - addPlayer, will prompt the user for their name,read fro mthe scanner, and delegates to the game's add plyaer method 
  - playGame method 
    - display the options 
    - call the method accrodingly 

### gameAction record 
- key : chasr field, which user press to select the action 
- prompt : which is displaed to the user to describe the specific action 
- action : Predicate

### the player interface 
- hsould have a single ab stract method 
  -name() returns string 

### the game class 
- should be abstract and generic , and a type paramter should be a type of Player 
- the class shoudl have 3 fields 
  - gameName 
  - list of players 
  - map of game actions 
- two abstract methods 
  - createNewPlayer 
  - getGameActions 

- concrete methods 
  - addPlayer 
    - takes name 
    - create isntance 
    - adding to the list 
    - returns that index 
  - executeGameAction will call the predicate's test method on the lambda expression on the action field 
  - methods references : 
    - printplayer 
    - quitGame 

### the conceptual game 

```mermaid

classDiagram
    class Player {
        <<interface>>
        +name() string
    }
    
    class GameConsole~T extends Game~? extends Player~~ {
        game: T 
        static scanner : Scanner 
        
        addPlayer(): int
        playGame(int playerIndex); 
    }
    
    class Game<T extends Player> {
        gameName: String 
        players: List<Player> 
        standardActions: Map<Character, GameAction> standardActions
        
        abstract createNewPlayer(String name): T 
        abstract getGameActiosn(int playerIndex): Map<Character, GameAction> 
        
        addPlayer(String name): int 
        executeGameAction(int player, GameAction action ) : boolean 
        printPlayer(int player): boolean 
        quitGame(int player): boolean
        
    }
    
    class GameAction {
        key: char
        prompt: String 
        action: Predicate<Integer> 
        
    }
```

