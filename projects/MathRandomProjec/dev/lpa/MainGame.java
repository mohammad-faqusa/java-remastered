package dev.lpa;

public class MainGame {



    public static void main(String[] args) {


//        List<Integer> currentice = new ArrayList<>(
//                List.of(2,2,4,4,4));
//
//        for (ScoredItem s : ScoredItem.values())  {
//
//            System.out.printf("Score for %s is %d %n", s , s.score(currentice));
//        }

        var console = new GameConsole<>(new DiceGame("Dice rolling game"));
        console.playGame(console.addPlayer());



    }
}
