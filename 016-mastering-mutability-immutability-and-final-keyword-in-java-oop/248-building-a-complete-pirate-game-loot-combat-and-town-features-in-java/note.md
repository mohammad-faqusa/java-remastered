## 248 Building a Complete Pirate Game: Loot, Combat, and Town Features in Java

### pirate game 
- adding functionality to the pirate game
  - you'bb be adding hidden treasure, town features, and oppoenents 
  - a town features will affect the health of your pirate 
  - for example 
    - run into alligator, substracts points 
    - if find fresh water , then spring 
  - loot 
    - increase score 
    - each item has different loot 

### combatant class 
- make copy of pirate 
- calling it combatant 
- and place in the pirate package 
- this class should be abstract and containt fields 
  - name, weapon, and game data 
- pirate extends combatant 
- create another combatant classes 
  - islander, soldier 

### enums 
- loot 
  - defines pirate treasure as gold oinst, neckles ... 
- feature : 
  - add to health

### town record 
- fields 
  - name , island, level, loot, features , and opponents 
- compact constructor to initialize randomized list of loot and features 
- 