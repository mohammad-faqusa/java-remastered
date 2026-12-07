import java.util.*;

public class Main {


    public static void main(String[] args) {

        List<Card> cards = new ArrayList<>(Card.getStandardDick());

//        System.out.println(cards);
        Card.printListDick(cards);

        Collections.shuffle(cards);

        System.out.println();

        Card.printListDick(cards);

        System.out.println();

        Card.sortCards(cards);
        Card.printListDick(cards);

        Card[] cardsArr = new Card[10];

        Card aceCard = Card.getFaceCard(Card.Suit.HEART, "a");
        Arrays.fill(cardsArr, aceCard);

        System.out.println();

        Card.printListDick(Arrays.asList(cardsArr));

        List<Card> cards2 = new ArrayList<>(52);
        Collections.fill(cards2, aceCard);

        System.out.println();

        List<Card> acesOfHearts = new ArrayList<>(Collections.nCopies(13, aceCard));
        Card.printListDick(acesOfHearts);

        System.out.println(cards2);
        System.out.println();
        Card.printListDick(cards2);


        Collections.addAll(cards, cardsArr);
        Card.printListDick(cards);

        Collections.copy(cards, acesOfHearts);
        Collections.copy(cards, acesOfHearts);
        Collections.copy(cards, acesOfHearts);

        System.out.println();
        System.out.println();
        Card.printListDick(cards);

        List<Card> cards3 = Card.getStandardDick();
        System.out.println();
        System.out.println();
        System.out.println("this is card 3");
        Card.printListDick(cards3);

        Collections.copy(cards3, acesOfHearts);
        System.out.println();
        System.out.println();
        System.out.println("this is card 3");
        Card.printListDick(cards3);

        List<Card> copyCards3 = new ArrayList<>(Collections.nCopies(52, null));
        Collections.copy(copyCards3, cards3);

        System.out.println();
        System.out.println("this is card 3 copy");
        Card.printListDick(copyCards3);

        List<Card> cards4 = new ArrayList<>(List.copyOf(cards3)); // return unmodifiable list
        System.out.println();
        System.out.println("this is card 4 copy");
        Card.printListDick(cards4);


        Collections.shuffle(cards4);

        System.out.println();
        System.out.println();
        Card.printListDick(cards4);

        Card.sortCards(cards4);

        System.out.println();
        System.out.println();
        Card.printListDick(cards4);

        List<Card> subCards = cards4.subList(10,20);
        System.out.println();
        System.out.println();
        Card.printListDick(subCards);

        System.out.println();
        System.out.println(Collections.indexOfSubList(cards4, subCards));
        System.out.println(cards4.containsAll(subCards));

        boolean disjoint = Collections.disjoint(cards4, subCards);
        System.out.println("disjoint = " + disjoint);

        boolean disjoint2 = Collections.disjoint(cards, subCards);
        System.out.println("disjoint = " + disjoint2);

        Card tenOfHeats = Card.getNumbericCard(Card.Suit.HEART, 10);
        Comparator<Card> sortingAlgorithm = Card.sortBySuitComparator().thenComparing(Card.sortByRankComparator());
//        Collections.shuffle(cards);
        int foundIndex = Collections.binarySearch(cards, tenOfHeats , sortingAlgorithm); // the list must be sorted
        System.out.println("foundIndex = " + foundIndex);
        System.out.println(cards.get(foundIndex));

        Collections.replaceAll(cards, Card.getFaceCard(Card.Suit.HEART, "q"), Card.getFaceCard(Card.Suit.HEART, "j"));

        System.out.println();
        Card.printListDick(cards);

        System.out.println();
        System.out.println("the frequency of ace of 13");
        System.out.println(Collections.frequency(cards, Card.getFaceCard(Card.Suit.HEART, "a")));


        System.out.println("The best card is " + Collections.max(cards, sortingAlgorithm));
        System.out.println("The worst card is " + Collections.min(cards, sortingAlgorithm));

        List<Card> copied = new ArrayList<>(cards.subList(5,20));
        Collections.rotate(copied, 2);
        System.out.println("Unrotated : " + cards.subList(5,20));
        System.out.println("rotated : " + copied);

        Collections.reverse(copied);
        System.out.println(copied);

    }

}
