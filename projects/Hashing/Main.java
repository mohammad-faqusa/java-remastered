import java.util.*;

public class Main {

    public static void main(String[] args) {

        // create strings in different ways , wit hthe same vlaue

        String name1 = "ahmad";
        String name2 = "ah" + "mad";

        List<String> names = new ArrayList<>(List.of(name1, name2));

        names.forEach(s -> System.out.println(s.hashCode()));

        Set<String> mySet = new HashSet<>(names);
        System.out.println(mySet);

        for (String s : mySet) {

            names.forEach(s2 -> {
                System.out.print(s + ((s == s2) ? " is equal to " : "not equal to" )+ s2);

            });
        }

        PlayingCard aceHearts = new PlayingCard("Hearts", "Ace");
        PlayingCard kingClubs = new PlayingCard("Clubs", "King");
        PlayingCard queenSpades = new PlayingCard("Spades", "Queen");


        System.out.println();
        List<PlayingCard> cards = Arrays.asList(aceHearts, kingClubs, queenSpades);
        cards.forEach(s -> System.out.println(s + " : " + s.hashCode()));

        Set<PlayingCard> deck = new HashSet<>();
        for (PlayingCard card : cards) {
            if(!deck.add(card)) {
                System.out.println("found a duplicate for " + card);
            }
        }
        System.out.println(deck);
    }
}
