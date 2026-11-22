## 139 LinkedList Overview: Memory, Big O, and Why LinkedList Exists

### array of primitive values

| index | value | address |
|-------|-------|---------|
| 0     | 34    | 100     |
| 1     | 50    | 104     |

### Arrays and Arraylists of refernce types

- store the references of the objects

- when adding items more than the capacity, this is costing operation

### big o notation

- constant amortized time cose
    - o (1)
    - the cost is the same, regardless of the number of elements we have in the list

### arraylist big o operations

| operation           | worst case | best case |
|---------------------|------------|-----------|
| add element         | o(1)       |           |
| add(index, element) | o(n)       | o(1)      |
| contains            | o(n)       | o(1)      |
| get(int index)      | o(1)       |           |
| indexOf             | o(n)       | O(1)      |
| remove(index)       | o(n)       | O(1)      |
| remove(element)     | o(n)       |           |
| set(index, element) | o(1)       |           |


### linked list 
- double linked list 
  - each element has : previous address, value , next address 
  - the link list has head and tail 

### array list vs linked list 
- array list is better when frequently storing and reading data 
  - if you know the maximum number of the items 
  - maximum elements : Integer.MAX_VALUE
- linked list 
  - manipulating a large amoun of elements 
  - maximum is not known , but may be great 
  - can exceed Integer.MAX_VALUE 

