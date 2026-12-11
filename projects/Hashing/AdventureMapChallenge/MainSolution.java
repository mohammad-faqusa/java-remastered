import java.util.Scanner;

public class MainSolution {

    public static void main(String[] args) {

        String myLocations = """
                lake, at the edge of the lake Tim,E:ocean,W:forest,S:well,N:cave
                ocean,on Tim's beach before an angry sea,W:lake
                cave, at the mouth of Tim's bat cave,E:ocean,W:forest,S:lake
                """;


        AdventureGame game = new AdventureGame(myLocations);


        game.play("lake");

        Scanner sc = new Scanner(System.in);

        while(true) {
            String direction = sc.nextLine().trim().toUpperCase().substring(0,1);
            if(direction.equalsIgnoreCase("q")) break;
            game.move(direction);
        }

    }
}
