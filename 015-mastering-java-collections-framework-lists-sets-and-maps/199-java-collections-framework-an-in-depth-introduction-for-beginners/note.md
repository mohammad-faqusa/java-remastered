## 199 Java Collections Framework: An In-Depth Introduction for Beginners

### the function interface 

- function <t , r > 
  - r apply (t )
- bifunction <t , u , r > 
  - r apply (t , u ) 
- unaryOperator <t> 
  - t (t) 
- binary operator 
  - t apply (t , t ) 

### examples 
- function : split  
- list.replaceAll , takes unary operator 
- Arrays.setAll : IntFunction 

### the supplier interface 
- method signature : T get() 
- 