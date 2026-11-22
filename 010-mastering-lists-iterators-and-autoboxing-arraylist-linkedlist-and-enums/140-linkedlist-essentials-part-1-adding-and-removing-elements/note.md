## 140 LinkedList Essentials (Part 1): Adding & Removing Elements

### linkedlist vs arraylist 
- array list is implemented on top of an array 
- linkedlist is doubly linkedlist 
  - implements also the queue and stack methods as well 
- both implements list's methods 

### queue (fifo) 
- remove an item, you poll the queue, getting the first element 
- you add, sending it to back of the line 
- single ended queues , always process from the start of the queue 
- doulbe ended : access both start and end 
- a double linked list is used in double queue 

### stack (lifo) 
- add , push on stack 
- get , pop from the stack 
- a linkedlist can be used as stack 


### practice 
- create project LinkedLists

```java

import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

//        LinkedList<String> placesToVisit = new LinkedList<>();
        var placesToVisit = new LinkedList<String>();
        System.out.println(placesToVisit.getClass().getName());

        placesToVisit.add("Sydney");
        placesToVisit.add(0, "Canberra");
        System.out.println(placesToVisit);

        addMoreElements(placesToVisit);
        System.out.println(placesToVisit);
//        placesToVisit.add("hebron");
//        System.out.println(placesToVisit);

        placesToVisit.addAll(List.of("Hebron", "Ramallah", "Jerico", "Nablus", "Jerusalem"));
        removeElements(placesToVisit);
        System.out.println(placesToVisit);

    }

    private static void addMoreElements(LinkedList<String> list) {
        list.addFirst("Darwin");
        list.addLast("Hobart");
        // queue methods
        list.offer("Melbourne");
        list.offerFirst("Brisbane");
        list.offerLast("Toowoomba");
        // stack methods
        list.push("Alice Springs");
    }

    private static void removeElements(LinkedList<String> list ) {
        list.remove(4);
        list.remove("Brisbane");

        System.out.println(list);
        String s1 = list.remove(); // removes first element
        System.out.println(s1 + " was removed");
        System.out.println(list);
        String s2 = list.removeFirst(); // removes the first element
        System.out.println(s2 + " is removed");
        System.out.println(list);
        String s3 = list.removeLast();
        System.out.println(s3 + " is removed");
        System.out.println(list);
        // queue/deque poll methods
        String p1 = list.poll(); // remove first element
        System.out.println(p1 + " is removed");
        System.out.println(list);
        String p2 = list.pollFirst(); // remove first element
        System.out.println(p2 + " is removed");
        System.out.println(list);
        String p3 = list.pollLast(); // removes the last element
        System.out.println(p3 + " is removed");
        System.out.println(list);

        list.push("Sydney");
        list.push("Brisbane");
        list.push("Canberra");
        System.out.println(list);

        String p4 = list.pop(); // removes the last element
        System.out.println(p4 + " is removed");
        System.out.println(list);
    }
}



```