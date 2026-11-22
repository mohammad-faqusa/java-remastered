## 145 Introduction to Autoboxing & Unboxing: Moving Between Primitives & Wrappers

### why don't all java collectiosn types support primitives 
- LinkedList <int> myIntegers = new LinkedList<>() 

- the code won't compile 
- so we have wrapper classes (Integer, Double, ... ) 

```jshelllanguage

Integer boxedInt = Integer.valueOf(15); 
//Integer boxedInt = new Integer(15); // deprecated code, no longer supported 
// Auto boxing 
Integer boxedInt = 15; 

// unboxing 
int autoUnboxed = boxedInt; 

```