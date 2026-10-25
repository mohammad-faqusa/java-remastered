## 013 Verify Java Installation and Explore Java Interactively with JShell

### links 

https://docs.oracle.com/en/java/javase/17/jshell/introduction-jshell.html#GUID-630F27C8-1195-4989-9F6B-2C51D46F52C8



### steps 
- in windows
  - check java version , in cmd 
  - write java 
    - can be on simple text editor 
    - compile and execute manually 
  - most likely use ide 
    - is the most common method 
    - a lot better formatting to read 

### jshell 
- read eval print loop 
- reads the command or code segment we type in 
- evaluates and executes the code, and often allows short cuts to be used 
- prints out the results of the evaluation or execution, without making the developer write the code to print the results 
- loops right back for more input (more code segments or commands) 

- jshell does not replace ide 


### jshell documentations 
- in the terminal type jshell 
- jshell commands 
  - list 
    - /list -all 
      - list the packages included in the environment
    - /lsit -start 
- write code, but don't want to be at the same type 
  - open { 
