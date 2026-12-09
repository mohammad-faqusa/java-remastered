## 213 Exploring LinkedHashSet and TreeSet: Ordered Sets in Java

### ordered set 
- linkedhashset , or tree set 

### linkedhashset 
- extends the hashset 
- use doubly linkedlist 
- the iteration order is the same as insertion order , the order is predictable 
- provide constant time performance
  - o1 for add contains nad remove 

### tree set 
- use data structure that is derivative from binary search tree or Btree 

### tree set interface hiararchy 
- collection 
  - set 
    - sortedset 
      - navigableset 

- elements implements comparable, can be elements of a tree set 
- if not, you must pass comparator to the constructor 
