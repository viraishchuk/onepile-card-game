import java.util.ArrayList;
import java.util.List;

/**
 * Create a pile of cards in the game
 * Every time a new card ask to be drawn it create a new pile(with number) so it make it easier to see how the cards was moved, from which pile to which
 * @author Vira Ishchuk
 * @version 18/04/2025
 */
//show a pile of cards in the game

public class Pile {
    private final List<AllCards> cards;
    private int pileNumber;

    //new empty pile with numbers for each pile
    public Pile(int pileNumber) {
        this.cards = new ArrayList<>();
        this.pileNumber = pileNumber;
    }

    public void addCard(AllCards card) {
        cards.add(card);
    }

    //all cards from another pile add to this pile
    public void addPile(Pile other) {
        cards.addAll(other.cards);
        other.cards.clear();
    }

    public AllCards peekTopCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.get(cards.size() - 1);
    }

    public List<AllCards> getCards() {
        return new ArrayList<>(cards);
    }

    //gets the number of cards in this pile
    public int size() {
        return cards.size();
    }

    //checks if this pile is empty
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public int getPileNumber() {
        return pileNumber;
    }


    public void setPileNumber(int pileNumber) {
        this.pileNumber = pileNumber;
    }

    //top card or empty string if pile is empty
    public String topCardToString() {
        AllCards topCard = peekTopCard();
        return topCard != null ? topCard.toString() : "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (AllCards card : cards) {
            sb.append(card.toString()).append(" ");
        }
        return sb.toString().trim();
    }
}
