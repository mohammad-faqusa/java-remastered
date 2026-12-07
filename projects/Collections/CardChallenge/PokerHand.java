import java.util.ArrayList;
import java.util.Collections;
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

    public Rank getRankFace(int faceDuplicates) {

        return switch (faceDuplicates) {

            case 4 -> Rank.FOUR_OF_A_KIND;
            case 3 -> {
                if (score == Rank.NONE) yield Rank.THREE_OF_KIND;
                yield Rank.FULL_HOUSE;
            }
            case 2 -> {
                if (score == Rank.NONE) yield Rank.ONE_PAIR;
                else if (score == Rank.ONE_PAIR) yield Rank.TWO_PAIR;
                else yield Rank.FULL_HOUSE;

            }
            default -> Rank.NONE;

        };

    }

    public void eval() {
        List<String> duplicates = new ArrayList<>();
        List<String> faceCards = new ArrayList<>(Collections.nCopies(hand.size(), ""));
        faceCards.replaceAll(s -> hand.get(faceCards.indexOf(s)).getFace());

        for (String faceCard : faceCards) {
            if(!duplicates.contains(faceCard) && Collections.frequency(faceCards, faceCard) > 1) duplicates.add(faceCard);
        }

        for (String duplicate : duplicates) {
            int first = faceCards.indexOf(duplicate);
            int last = faceCards.lastIndexOf(duplicate);
            int rankCount = last - first + 1;
            List<Card> sub = hand.subList(first, last + 1);
            keepers.addAll(sub);
            score = getRankFace(rankCount);
        }
    }
    @Override
    public String toString() {
        return "%d. %-16s Rank: %d %-40s %s".formatted(playerId, score.name(), score.ordinal(), hand, (discards.size() > 0 ) ? "Discards : " + discards : "");
    }
}
