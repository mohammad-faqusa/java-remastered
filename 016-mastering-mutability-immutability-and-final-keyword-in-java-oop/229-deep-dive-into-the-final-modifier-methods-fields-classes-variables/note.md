## 229 Deep Dive into the Final Modifier: Methods, Fields, Classes, Variables


### the final modifier in java : 
- a final methods can't be overriden 
- a final field can't be reasigned 
- a final static field , can't be ressigned , 
  - a field disclared on interface is always public static final 
- a final class can't be overriden , meaning no class use it in the extends clause 
- a final variable in a block , once initialized , can't be reassigned in that block 
- final method parameter , means that you can't assign a different value to that parameter in the method code block 

### using the final modifier on methods 
- when wanting to restrict subclasses to override 
- using final on an instance method means subclasses can't override it 
- using final on a class (static) method means subclasses can't hide it 

