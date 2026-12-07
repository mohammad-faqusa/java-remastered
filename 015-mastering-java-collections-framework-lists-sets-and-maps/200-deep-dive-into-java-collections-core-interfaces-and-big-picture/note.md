## 200 Deep Dive into Java Collections: Core Interfaces and Big Picture

### A Collection 
- a group of objects 
- we have different collection types ; 
  - arrays
  - lists 
  - vectors 
  - sets 
  - queues 
  - tables 
  - dictionaries and maps 
- these collectiosn are differentiated in hwo they are stored in the memory, how objects are retrieved and ordered, and whether they allow null values or duplicate entries 

### A colllection framework 
- a unified architecture for representing and maniputlating collections, enabling collections to be manipulated independently of implementation detials 

### what is the framework , and what is not ? 
- Arrays is not considered as a part of this 
- all collection objects implements the collection interface with exception of maps 

### the collection interface  

```mermaid
classDiagram
    class Collection {
        add(E)
        addAll(Collection)
        clear()
        contains(Object o)
        cotainsAll(Collection) 
        iterator()
        remove(o)
        removeAll(Collection)
        removeIf(Predicate)
        retainAll(Collection)
    }
```

### the collection interface 
```mermaid

classDiagram
    class List {
        add(int index, E element)
        get(int index)
        indexOf()
        lastIndexOf()
        ListIterator<E> listiterator() 
        of()
        remove(int index)
        set()
        sort()
        sublist() 
    }
```

- a list can be either indexed as an arraylist, or not like linkedlist , but a linikedlist support all of these methods as well 


### Collections - The big picture 

```mermaid
classDiagram 
    class Collection 
    class List
    class Set 
    class Queue 
    class SortedSet 
    class Deque 
    class Map
    class SortedMap
    
    class LinkedList
    class ArrayList 
    
    Collection --|> List
    Collection --|> Queue
    Collection --|> Set
    
    List --|> ArrayList
    List --|> LinkedList
    
    Set --|> SortedSet
    Queue --|> Deque 
    
    class Map 
    class SortedMap
    
    Map --|> SortedMap
    

```

