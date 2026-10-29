## 055 Practical Method Overloading Challenge To Strengthen Java Expertise

### overlaoded method challenge instructions 
- create two methods with the same name : `convertToCentimeters`. 
  - 1 parameter 
    - type int, reperesetn hight in inches . 
  - 2 parameters 
    - type int , hieght in feet
    - type int, inches 
    - this method convert feet and inches to inches, then call the first method 
  - return type double 

- 1 inch = 2.54 cm 
- 1 foot = 12 inches 

```java
public class Main {

  static void main() {
    
      
  }
  
  public static double convertToCentimeters(int inches) {
      
      return inches * 2.54; 
      
  }
  public static double convertToCentimeters(int feet, int inches) {
      
      return convertToCentimeters(feet * 12 + inches); 
  }
}
```