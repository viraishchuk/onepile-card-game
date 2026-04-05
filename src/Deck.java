import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Shows a deck of playing cards, Basic cards and joker
 * @author Vira Ishchuk
 * @version 18/04/2025
 */

public class Deck {
    private final List<AllCards> cards;
    private boolean shuffleAbility = false; // This deck has not been shuffled yet

    //new deck
    public Deck() {
        cards = new ArrayList<>();
        initDeck();
    }

    //initialise the deck (all cards) in order

    private void initDeck() {
        // 52 basic cards in order (rank,then suit)
        for (BasicCard.Rank rank : BasicCard.Rank.values()) {
            for (BasicCard.Suit suit : BasicCard.Suit.values()) {
                cards.add(new BasicCard(suit, rank));
            }
        }

        // Add 1 joker
        cards.add(new Joker());
    }

    //shuffles the deck
    public void shuffle() {
        Collections.shuffle(cards);
        shuffleAbility = true;
    }

    //return draw card from the top of the deck or null if deck is empty
    public AllCards drawCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    //checks if the deck is empty
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    //gets the number of cards remaining in the deck
    public int cardsRemaining() {
        return cards.size();
    }


    //gets the list of remaining cards in the deck
    public List<AllCards> getRemainingCards() {
        return new ArrayList<>(cards);
    }


    //checks if the deck has been shuffled
    public boolean shuffleAbility() {
        return shuffleAbility;
    }

    //string representation of the entire deck
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (AllCards card : cards) {
            sb.append(card.toString()).append(" ");
        }

        return sb.toString().trim();//build and remove extra spaces (https://www.geeksforgeeks.org/stringbuilder-tostring-method-in-java-with-examples/)
    }
}
