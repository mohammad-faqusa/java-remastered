## 177 Final Generics Challenge: Integrating Bounded Types & Comparators

### putting this all together 
- start with some code , that we just talked about 
- be sure to start with the student and lpaStudent classes , as well as the query item interface and QueryList class 


- change the QueryList to extend ArrayList , removing teh items field 
- add a Student id field to the Student class, and implement a way to compare Students, so that students are naturally ordered by a student id. 
- implement at least one other mechanism for comparing by course or year, or for LPAStudents, by percent complete; 
- override the matchfieldvalue method on the lpastudent , so return students not matched on percent complete equal to value 
