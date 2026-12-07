import java.util.ArrayList;
import java.util.List;

public class PokerHand {

    private List<Card> hand;
    private List<Card> keepers;
    private List<Card> discards;
    private Rank score   = Rank.NONE;

    private int playerId;

    public PokerHand(int playerId, List<Card> hand) {
        hand.sort(Card.sortRankReverseSuit());
        this.playerId = playerId;
        this.hand = hand;
        keepers = new ArrayList<>(hand.size());
        discards = new ArrayList<>(hand.size());
    }


    @Override
    public String toString() {
        return "%d. %-16s Rank: %d %-40s %s".formatted(playerId, score.name(), score.ordinal(), hand, (discards.size() > 0 ) ? "Discards : " + discards : "");
    }
}
