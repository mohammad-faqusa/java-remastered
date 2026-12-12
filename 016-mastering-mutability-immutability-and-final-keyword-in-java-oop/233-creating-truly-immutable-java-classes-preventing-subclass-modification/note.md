## 233 Creating Truly Immutable Java Classes: Preventing Subclass Modification

### Strategies for declaring a class, to produce immutable objects 

- make instance fields private and final 
- do not define any setter methods 
- create defensive copies 
- use a constructor or factory method to set data, makign copies of mutable references data 
- mark the class final, or make all constructors private 

