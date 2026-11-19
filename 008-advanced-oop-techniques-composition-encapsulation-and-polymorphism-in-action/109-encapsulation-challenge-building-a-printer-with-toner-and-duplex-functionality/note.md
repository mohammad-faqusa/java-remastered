## 109 Encapsulation Challenge: Building a Printer with Toner and Duplex Functionality

### challange 
- create class printer 

```mermaid

classDiagram
    
    class Printer {
        
        tonerLevel:int 
        pagesPrinted:int
        duplex:boolean 
        
        addToner(int tonerAmount):int 
        printPages(int pages):int 
    }
```

- toner level should not exceed 100 , and belo 0 
  - if more, return -1 
- printPages
  - determine how many sheets of paper will be printed 
  - take account the duplex value 
  - return the calculated number of sheets of paper 
  - the sheet number should be added to the pagesPrinted field 
  - if it is duplex , print a message that is's a duplex printer