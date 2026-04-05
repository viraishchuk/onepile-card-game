/**
 * Create a regular card (the main 52 cards) with suit and rank
 * @author Vira Ishchuk
 * @version 18/04/2025
 */

public class BasicCard extends AllCards {
    private final Suit suit;
    private final Rank rank;


    /**
     * construction for the Basic card with suit and rank
     *
     * @param suit
     * @param rank
     */
    public BasicCard(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }


    // get methods
    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    // because this method was declared in superclass in subclass we override it
    @Override
    public boolean matchAbility(AllCards other) {
        if (other instanceof BasicCard) {
            BasicCard otherCard = (BasicCard) other;
            return this.rank == otherCard.rank || this.suit == otherCard.suit; // we check if cards equal by suit,rank
        } else if (other instanceof Joker) {
            return false; // standard cards can not be matched with Jokers
        }
        return false;
    }

    @Override
    public String toString() {
        return rank.getSymbol() + suit.getSymbol();
    }

    public enum Suit {
        Clubs("C"), Diamonds("D"), Hearts("H"), Spades("S");

        private final String symbol;

        Suit(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    public enum Rank {
        Ace("A", 1), Two("2", 2), Three("3", 3), Four("4", 4), Five("5", 5),
        Six("6", 6), Seven("7", 7), Eight("8", 8), Nine("9", 9), Ten("10", 10),
        Jack("J", 11), Queen("Q", 12), King("K", 13);

        private final String symbol;
        private final int value;

        Rank(String symbol, int value) {
            this.symbol = symbol;
            this.value = value;
        }

        public String getSymbol() {
            return symbol;
        }

        public int getValue() {
            return value;
        }
    }
}
