## 105 Assembling a Personal Computer: Real-World Composition and Object Management

### if you don't want to access the components directly 
- comment all getter methods in PersonalComputer 
- add helper methods 
  - drawlogo 
  - powerup 

### why compositoin is preferred over inheritance 
- is more flexible , can add parts and remove them 
- provide code reuse outside of class hiararchy 
- inheritance breaks encapsulation because subclasses may need a direct access 

### inheritance is less flexible 
- adding a class or remove a class from a hiarrarchy impact all the other classes 
- any new subclasses may not need all the functionality or attributes 

### adding a digital product 

- for example a physical product has width and length 
- but hte digital product has not, 
  - so we can't inherit from the product 

### better approach 

- product has no length and width 
- mother board inherit from the product 
- motherboard compose the dimenstions (width and length ) 
- 
