## 195 Understanding the Most Complex Method References: Unbounded Receiver Explained


### some terminology 
- a type reference refers to a class name, an interface name, an enum name, or a record name. 
- Static methods are usually called using Type references but can also be called by instanced in our code. 
- this is not tru for method references 
- static methods , in method references and lambda expressions , must be invoked using a reference type only

- there are two ways to call an instance method 
- thie first is when you refer to the method with an instance derived from the enclosing code. 
- this instance is declared outside of the method reference
- The System.out::println method reference is an exmaple of this 
- you'll find tha some web sites call this instance a Bounded Receiver, and I actually like that terminology as a differentiator. 
- A bounded receiver is an instance derived from the enclosing code, used in the lambda expression on which the method will be invoked

- the second way to call an instance method is where the confusion starts 
- the instance used to invoke the method will be the first argument passed to the lambda expression or method reference when executed 
- This is known in some places as the Unbounded Receiver.
- It gets dynamically bound to the first argument, which is passed to the lambda expression when the method is executed
- Unfortunately, this looks as awful lot like a static method reference using a reference type. 

- this means there are two method references that resemble each otehr but have two very different meanings 
  - the first does call a static method and uses a reference type to do it 
  - you say this earlier, when I used the sum method on the integer wrapper class 
    - Integer::sum 
  - there is another : String::concat 
    - is not static method , it is an instance method that is called on a specific stirng object 
    - so why this method reference is valid ? 
    - you could never call concat from the String class directly, because it needs to be called on a specific instance 
  - I just said from previous slides , that instance methods cannot be called using References types 
    - but the example shown here, is a special syntax, when its declared in the right context meaning when its associated to the right type of interface 
```jshelllanguage
String::concat
```
- this is valid when you use a method refernce in the context of an unbounded receiver 

- remember, the unbounded receiver means that the first argument becomes the instance used on which the methods get invoked 
- Any method reference that uses String::concat, must be in the context of a two parameter functional method 
- The first parameter is the string instance on which the concat method gets invoked, and the second argument is the string argument passed to the concat methdo 
- 


|type    |syntax   |method reference example    |corresponding lambda expression    |
|---|---|---|---|
|static methdo    |className::staticMethodName(p1,p2..pn)   |Integer::sum   |(p1,p2) -> p1 + p2   |
|instance method of a particualr bounded object    |   |   |   |
|   |   |   |   |
|   |   |   |   |
