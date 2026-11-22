import java.util.LinkedList;
import java.util.ListIterator;

public class Main {

//    public static void main(String[] args) {
//
////        LinkedList<String> placesToVisit = new LinkedList<>();
//        var placesToVisit = new LinkedList<String>();
//        System.out.println(placesToVisit.getClass().getName());
//
//        placesToVisit.add("Sydney");
//        placesToVisit.add(0, "Canberra");
//        System.out.println(placesToVisit);
//
//        addMoreElements(placesToVisit);
//        System.out.println(placesToVisit);
////        placesToVisit.add("hebron");
////        System.out.println(placesToVisit);
//
////        placesToVisit.addAll(List.of("Hebron", "Ramallah", "Jerico", "Nablus", "Jerusalem"));
////        removeElements(placesToVisit);
////        System.out.println(placesToVisit);
//
////        gettingElements(placesToVisit);
//
////        printItinerary3(placesToVisit);
//
////        testIterator(placesToVisit);
//    }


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

    private static void gettingElements(LinkedList<String> list) {

        System.out.println("Retrieved Element = " + list.get(4));

        System.out.println("First Element = " + list.getFirst());
        System.out.println("Last Element = " + list.getLast());

        System.out.println("Darwin is at position: " + list.indexOf("Darwin"));
        System.out.println("Melbourne is at position: " +
                list.lastIndexOf("Melbourne"));

        // queue methods
        System.out.println("Element from element() = " + list.element());
        // stack retrieval methods
        System.out.println("Element from peek() = " + list.peek());
        System.out.println("Element from peekFirst() = " + list.peekFirst());
        System.out.println("Element from peekLast() = " + list.peekLast());


    }

    public static void printItinerary(LinkedList<String> list) {

        System.out.println("Trip starts at " + list.getFirst());
        for (int i = 1; i < list.size(); i++) {
            System.out.println("--> From: " + list.get(i-1) + " to " + list.get(i));
        }
        System.out.println("Trip ends at " + list.getLast());
    }

    public static void printItinerary2(LinkedList<String> list) {

        System.out.println("Trip starts at " + list.getFirst());
        String previousTown = list.getFirst();
        for(String town : list) {
            System.out.println("--> From: " + previousTown + " to " + town);
            previousTown = town;
        }
        System.out.println("Trip ends at " + list.getLast());
    }

    public static void printItinerary3(LinkedList<String> list) {

        System.out.println("Trip starts at " + list.getFirst());
        String previousTown = list.getFirst();
        ListIterator<String> iterator = list.listIterator(1);


        while(iterator.hasNext()) {
            var town = iterator.next();
            System.out.println("--> From: " + previousTown + " to " + town);
            previousTown = town;
        }
        System.out.println("Trip ends at " + list.getLast());
    }

    private static void testIterator(LinkedList<String> list) {

        var iterator = list.iterator();
        while(iterator.hasNext()) {
            if(iterator.next().equals("Brisbane")) {
                iterator.remove();
                System.out.println("Brisbane is removed");
            }
        }
        System.out.println(list);
    }
}

