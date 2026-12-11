## 219 Mastering Map View Collections: keySet, values, and entrySet in Java

### what is view 
- is not storing elements, but depends on a backing collection that stores the data elements 
- you saw this with the headSet, tailSet, and subSet on Sets 
- a list backed by an array , Arrays.asList 
- remember when we make changed to that list, the changes are reflected in the underlying array , and vicee versa 
- the funcitonality is avaialable but with limited features, so we can't add or remove elements as an example 

### the purpose of view collections 
- hide the data of underlying details structure 

### The hash map implementations 
- map entry 
  - hashmap node 
- map 
  - hashmap compose hashmap node 


### the map view collections 
- keySet() 
- entrySet() 
- values() 
- can be retrieved using : entrySet 


