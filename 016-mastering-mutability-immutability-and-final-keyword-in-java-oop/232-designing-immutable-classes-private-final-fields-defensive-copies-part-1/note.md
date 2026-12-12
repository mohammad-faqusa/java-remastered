## 232 Designing Immutable Classes: Private Final Fields, Defensive Copies - Part 1

### immutable ob ject 
- does not change state 
- secure object, meaning that callign code can't maliciosly or mistakely alter it 
- simplified concurrency design 

### strategies to make immutable object 
- make instance fields private and final 
- do not define any setter method 
- create defensive copies in any getter s
- use a construcctor or factory method to set data, making copies of mutable reference data. 
- mark the class final or make all constructors private 

