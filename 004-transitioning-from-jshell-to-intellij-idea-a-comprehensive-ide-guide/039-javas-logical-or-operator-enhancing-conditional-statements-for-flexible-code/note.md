## 039 Java's Logical OR Operator: Enhancing Conditional Statements for Flexible Code


### using paranthesis and logical or operato 

```jshelllanguage

        if(topScore > secondTopScore && topScore < 100) {
            System.out.println("greater than second top score and less than 100");
        }
```

### the logical and  , or operators 
- or  
  - one of conditions is true 
- and 
  - the conditions are true 

```jshelllanguage

        int topScore = 100, secondTopScore = 60; 

        if(topScore > secondTopScore && topScore < 100) {
            System.out.println("greater than second top score and less than 100");
        }
        
        if((topScore > 90 ) || (secondTopScore <= 90)) {
            
        }
```