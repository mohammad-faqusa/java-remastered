import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Card  {


    public String getFace() {
        return face;
    }

    public enum Suit{CLUB, DIAMOND, HEART, SPADE;

        private char getSymbolNumber() {
            return (char) switch(this) {
                case CLUB -> 9827;
                case DIAMOND -> 9830;
                case HEART -> 9829;
                case SPADE -> 9824;
            };
        }

    }

    private Suit suit;
    private String face;
    private int rank;

    private Card(Suit suit, String face, int rank) {
        this.suit = suit;
        this.face = face;
        this.rank = rank;
    }

    public static Card getNumbericCard(Suit suit , int number) {
        if(number < 2 || number > 10) return null;
        return new Card(suit, number + "", number - 1);
    }

    public static Card getFaceCard(Suit suit, String appreviation) {
        return new Card(suit, appreviation, switch (appreviation.toLowerCase()) {
            case "j" -> 10;
            case "q" -> 11;
            case "k" -> 12;
            case "a" -> 13;
            default -> 0;
        });
    }

    int getRank() {
        return  rank;
    }

    public static List<Card> getStandardDick() {
        List<Card> cards = new ArrayList<>();

        for (var suit : Suit.values()) {

            for (int i = 2; i <= 10; i++) {
                cards.add(getNumbericCard(suit, i));
            }

            Arrays.asList("jqka".split("")).forEach( s -> {
                cards.add(getFaceCard(suit, s));
            });
        }

        return cards;
    }

    private int getSuitIndex() {
        return suit.getSymbolNumber();
    }

    public static void sortCards(List<Card> cards) {
        cards.sort(sortBySuitComparator().thenComparing(sortByRankComparator()));
    }

    public static Comparator<Card> sortBySuitComparator() {

        return Comparator.comparing(Card::getSuitIndex);
    }

    public static Comparator<Card> sortByRankComparator() {
        return Comparator.comparing(Card::getRank);
    }

    public static void printListDick(List<Card> cards) {
        for (int i = 1; i <= cards.size(); i++) {
            System.out.print(cards.get(i-1) + " ");
            if(i % 13 == 0) System.out.println();
        }
    }

    public static Comparator<Card> sortRankReverseSuit() {
        return Comparator.comparing(Card::getRank).reversed().thenComparing(Card::getSuitIndex);
    }



    @Override
    public String toString() {
        return face + suit.getSymbolNumber() + rank;
    }
}
