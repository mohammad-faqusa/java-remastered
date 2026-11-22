import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) {

        ArrayList<String> groceries = new ArrayList<>();

        boolean flag = true;

        while (flag) {

            printActions();
            switch (Integer.parseInt(sc.nextLine())) { // compound expression
                case 0 -> flag = false;
                case 1 -> addItems(groceries);
                case 2 -> removeItems(groceries);
                default -> flag = false;
            }
            groceries.sort(Comparator.naturalOrder());
            System.out.println(groceries);
        }


    }

    private static void addItems(ArrayList<String> groceries) {
        System.out.println("Add items sepereated by commas");
        String[] items = sc.nextLine().split(",");
        for (String item : items) {
            String trimmed = item.trim();
            if (groceries.indexOf(trimmed) < 0) {
                groceries.add(trimmed);
            }
        }
    }

    private static void removeItems(ArrayList<String> groceries) {
        System.out.println("Add items sepereated by commas");
        String[] items = sc.nextLine().split(",");
        for (String item : items) {
            String trimmed = item.trim();
            groceries.remove(trimmed);
        }
    }

    private static void printActions() {
        String textBlock = """
                Avaialbe actions : 
                0 - to shutdown 
                1 - to add item(s) to list (comma delimieted) 
                2 - to revmove any items (comma deleted list)
                
                Enter a number for which action you want to do 
                
                """;
        System.out.println(textBlock);

    }

}
