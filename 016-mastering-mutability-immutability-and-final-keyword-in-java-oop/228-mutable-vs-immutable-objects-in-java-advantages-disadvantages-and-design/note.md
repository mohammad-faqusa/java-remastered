## 228 Mutable vs Immutable Objects in Java: Advantages, Disadvantages, and Design


### mutable vs immutable 
- an object with constant and final state, code is prevented to be chage, then it is immutable 
- mutable : does not remains constants 

### immutable objects 
- protect from side affects : unplanned chagnes 
- is thread safe 
- allow us to use collectiosn and operations more efficient 

### immutable disadvantages 
- can't be modified 
- remember String vs StringBuilder 

### classes design 
- Pojos and java beans are not by desing immutable,therefore this architecture is not preferred 
- most useful tools to build immutable classes , is final access modifier 

