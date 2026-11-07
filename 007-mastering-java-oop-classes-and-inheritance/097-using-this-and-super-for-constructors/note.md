## 097 Using this and super for Constructors

### this vs super 
- super 
  - to call parents methdos or members
- this 
  - current class memebers or methods 

- we can use these anywhere , except for static elements such as static methods 

- super usually is used for method overriding 

- the (), for super() and this(), for constructor call 
  - this() can only be called in a constructor , and at the first statemetn 
  - the compiler puts default call to super(), if we don't add it , and its always call teh no arguemtn constructor 
  - the call super() must be the first statement 

### try to use constructor call overloading , as possible 
- avoid duplicating
- this is called constructor chaining 

