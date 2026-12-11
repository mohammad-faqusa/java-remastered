import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AdventureMain {

    public static void main(String[] args) {

        Map<String, Map<String, String>> board = new HashMap<>();

        board.put("forest", new HashMap<>());
        board.get("forest").put("w", "lake");
        board.get("forest").put("s", "road");

        board.put("road", new HashMap<>());
        board.get("road").put("n", "forest");
        board.get("road").put("s", "valley");
        board.get("road").put("w", "hill");
        board.get("road").put("e", "well house");


        board.put("lake", new HashMap<>());
        board.get("lake").put("e", "forest");
        board.get("lake").put("s", "well house");


        board.put("valley", new HashMap<>());
        board.get("valley").put("n", "road");
        board.get("valley").put("e", "stream");
        board.get("valley").put("w", "hill");

        board.put("hill", new HashMap<>());
        board.get("hill").put("e", "road, valley");


        board.put("well house", new HashMap<>());
        board.get("well house").put("n", "lake");
        board.get("well house").put("s", "stream");
        board.get("well house").put("w", "road");

        board.put("stream", new HashMap<>());
        board.get("stream").put("n", "well house");
        board.get("stream").put("w", "valley");


        Scanner sc = new Scanner(System.in);

        boolean quit = false;

        Map.Entry<String, Map<String, String>> walker = Map.entry("road", board.get("road"));

        while(!quit ) {

            System.out.println("what is the next step ? ");
            walker.getValue().entrySet().forEach((s) -> {
                System.out.println("'%s' goint to %s".formatted(s.getKey(), s.getValue()));
            });

            String nextMove  = sc.nextLine();
            if(nextMove.equalsIgnoreCase("q")) quit = true;

            if(walker.getValue().containsKey(nextMove)) {



                String distinationName = walker.getValue().get(nextMove);

                if(distinationName.contains(",")) {
                    distinationName = distinationName.replaceAll(" ", "");
                    System.out.println("this is the distination name " + distinationName);
                    String[] distinationArr = distinationName.split(",");
                    System.out.println("going to which one ?");
                    for (String s : distinationArr) {
                        System.out.print(s + " ");
                    }

                    String newDistination = sc.nextLine();
                    System.out.println(Arrays.toString(distinationArr));
                    if(Arrays.asList(distinationArr).contains(newDistination)) {
                        distinationName = newDistination;
                    } else {
                        System.out.println("invalid input");
                        continue;
                    }
                }
                Map<String, String> distinationValue = board.get(distinationName);



                walker = Map.entry(distinationName, distinationValue);


            } else {
                System.out.println("invalid input, please try again");
            }
        }

    }
}
