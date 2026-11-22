import java.util.LinkedList;
import java.util.Scanner;

public class MainChallenge {

    private static Scanner sc = new Scanner(System.in);
    private static LinkedList<Town> towns = new LinkedList<>();
    private static Town currentTown;


    public static void main(String[] args) {

        createTowns();
        printTowns();

        System.out.println("Enter the choice");

        boolean flag = true;

        var iterator = towns.listIterator();
        int distance = 0;

        boolean movingForward = true;
        boolean movingBackward = false;

        printActions();

        while(flag) {

            switch (sc.nextLine().toLowerCase().charAt(0)) {
                case 'f' -> {
                    movingForward = true;
                    if(!iterator.hasNext()) {
                        System.out.println("this is the last point: " + (currentTown != null ? currentTown.getName() : ""));
                        continue;
                    }
                    if(movingBackward) {
                        currentTown = iterator.next();
                        movingBackward = false;
                    }
                    currentTown = iterator.next();
                    System.out.println("Going to " + currentTown.getName() + " which is in " + (currentTown.getDistance() - distance));
                    distance += currentTown.getDistance() - distance;

                }

                case 'b' -> {
                    movingBackward = true;
                    if(!iterator.hasPrevious()) {
                        System.out.println("this is the first point: " + (currentTown != null ? currentTown.getName() : "") );
                        continue;
                    }
                    if(movingForward) {
                        currentTown = iterator.previous();
                        movingForward = false;
                    }
                    currentTown = iterator.previous();
                    System.out.println("Going to " + currentTown.getName() + " which is in " + (distance - currentTown.getDistance()));
                    distance -= distance - currentTown.getDistance();

                }

                case 'l' -> {
                    printTowns();
                    System.out.println("The current town is : " + currentTown.getName());
                }

                case 'm' -> {
                    printActions();
                }

                case 'q' -> {
                    flag = false;
                }

                default -> {
                    System.out.println("Invalid option. Please try again");
                }
            }
        }

        System.out.println("Exiting from the program");

    }

    private static void printActions() {

        String actions = """
                Availabe actions (select word or letter): 
                (F)orward
                (B)ackward
                (L)ist Places
                (M)enu
                (Q)uit
                """;
        System.out.println(actions);
    }

    private static boolean addToTowns(Town town) {
        if(hasTown(town)) return false;

        var iterator = towns.listIterator();
        while(iterator.hasNext()) {
            if(town.getDistance() < iterator.next().getDistance()) {
                iterator.previous();
                iterator.add(town);
                return true;
            }
        }
        iterator.add(town);
        return true;
    }

    private static boolean hasTown(Town town) {
        for (Town t : towns) {
            if(t.getName().equalsIgnoreCase(town.getName())) return true;
        }
        return false;
    }

    private static void createTowns() {
        addToTowns(new Town("Adelaide", 1374));
        addToTowns(new Town("Alice Springs", 2771));
        addToTowns(new Town("Brisbane", 917));
        addToTowns(new Town("Darwin", 3972));
        addToTowns(new Town("Melbourne", 877));
        addToTowns(new Town("Perth", 3923));

    }

    private static void printTowns() {

        for (Town town : towns) {
            System.out.println(town.getName() + ": " + town.getDistance());
        }
    }
}
