import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class Game {


    private int pokerHands;
    private int cardsPerHand;
    private List<Card> deck = Card.getStandardDick();
    private List<Card> cardsInHands;
    private List<Card> remained;
    private List<PokerHand> players;

    public Game(int pokerHands, int cardsPerHand) {
        this.pokerHands = pokerHands;
        this.cardsPerHand = cardsPerHand;
        players = new ArrayList<>(pokerHands);
    }


    public static void main(String[] args) {

        Game game = new Game(8 ,5 );
        game.startPlay();
        game.deal();

        System.out.println("-".repeat(30));
        System.out.println("The players ");

        Consumer<PokerHand> evaluatePlayer = PokerHand::eval;
        game.players.forEach(evaluatePlayer.andThen(System.out::println));



    }

    public void startPlay() {

        System.out.println("The following cards deck : ");
        Card.printListDick(deck);

        System.out.println();
        System.out.println("After shuffling the cards ");

        Collections.shuffle(deck);

        Collections.rotate(deck, 26);

        Random random = new Random();

        int middleCardIndex = random.nextInt(20, 30);
        Collections.rotate(deck, middleCardIndex);

        Card.printListDick(deck);


    }

    public void deal() {

        Card[][] hands = new Card[pokerHands][cardsPerHand];
        int cardIndex = 0;

        for (Card[] hand : hands) {
            for (int i = 0; i < hand.length; i++) {
                hand[i] = deck.get(cardIndex++);
            }
        }

        int playerCount = 1;
        System.out.println();
        for (Card[] hand : hands) {
            players.add(new PokerHand(playerCount++, new ArrayList<>(List.of(hand))));
        }



    }


    private static void printPlayerCards(List<Card> playerCards) {
        for (int i = 0; i < playerCards.size(); i++) {
            System.out.print(playerCards.get(i) + " ");
            if ((i + 1) % 13 == 0) System.out.println();
        }
    }

    private static void printPlayers(List<List<Card>> players) {
        int count = 1;

        for (List<Card> player : players) {
            System.out.println("Player " + count++);
            printPlayerCards(player);
            System.out.println();
        }
    }
}
