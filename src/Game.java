import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Represents a game of Onepile. Holds the deck, active piles, and player state.
 *
 * @author Vira Ishchuk
 * @version 18/04/2025
 */

public class Game {
    private Deck deck;
    private final List<Pile> piles;
    private final ResultManager resultManager;
    private final String playerName;
    private final Scanner scanner;

    // represent a game for this particular player
    public Game(String playerName) {
        this.deck = new Deck();
        this.piles = new ArrayList<>();
        this.resultManager = new ResultManager();
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }

    // check if the drawn card is a joker
    public boolean getLastDrawnCardJoker() {
        if (piles.isEmpty()) {
            return false;
        }

        // most recent pile
        Pile lastPile = piles.get(piles.size() - 1);

        //check if the top card of that pile is a joker
        AllCards topCard = lastPile.peekTopCard();
        return topCard instanceof Joker;
    }

    //show full pack of card
    public void showFullPack() {
        if (deck.cardsRemaining() == 0) {
            System.out.println("No cards in the deck");
            return;
        }

        // Show actual card values
        System.out.println("Full pack: " + deck);
        System.out.println("Cards remaining: " + deck.cardsRemaining());
    }

    //Shuffles cards
    public void shuffleDeck() {
        // Only allow shuffling if game hasn't started
        if (!piles.isEmpty()) {
            System.out.println("Too late to shuffle the deck, game has already started");
            return;
        }

        deck = new Deck();
        deck.shuffle();
        System.out.println("Deck has been shuffled");
    }

    /**
     * Joker card creative ability
     * When a Joker is drawn, the player can choose between two options:
     * 1) Reshuffle the remaining cards in the deck
     * 2) Remove the Joker and continue
     *
     * @return true if an action was taken and false otherwise
     */
    public boolean jokerReshuffle() {
        // Only proceed if the last drawn card is a Joker
        if (!getLastDrawnCardJoker()) {
            return false; // Silently return without message
        }

        System.out.println("Joker card drawn. Make a decision on the next move:");
        System.out.println("1. Reshuffle the remaining " + deck.cardsRemaining() + " cards in the deck");
        System.out.println("2. Remove the Joker and continue");

        int choice = 0;

        while (choice != 1 && choice != 2) {
            System.out.print("Enter your choice 1 or 2 : ");
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (choice != 1 && choice != 2) {
                    System.out.println("Invalid input. Please enter 1 or 2");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number");
                scanner.nextLine(); // Consume invalid input
            }
        }

        if (choice == 1) {
            // Option 1 - Reshuffle the deck
            if (deck.cardsRemaining() < 2) {
                System.out.println("Not enough cards left to reshuffle");
                return false;
            }

            deck.shuffle();
            System.out.println("Deck has been reshuffled");
        } else {
            // Option 2: Remove the Joker
            if (piles.isEmpty()) {
                return false;
            }

            // Remove the last pile (with Joker)
            int lastIndex = piles.size() - 1;
            piles.remove(lastIndex);
            renewPileNumbers();

            System.out.println("Joker has been removed");
        }

        return true;
    }

    // deals a card from the deck to a new pile
    public boolean dealCard() {
        if (deck.isEmpty()) {
            System.out.println("No more cards to deal.");
            return false;
        }

        AllCards card = deck.drawCard();
        Pile newPile = new Pile(piles.size() + 1);
        newPile.addCard(card);
        piles.add(newPile);

        renewPileNumbers();

        // Print the new state and show the actual card value
        System.out.println("Dealt card: " + card);
        cardsInPlay();

        return true;
    }

    private void renewPileNumbers() {
        for (int i = 0; i < piles.size(); i++) {
            piles.get(i).setPileNumber(i + 1);
        }
    }

    //all cards currently in play
    public void cardsInPlay() {
        if (piles.isEmpty()) {
            System.out.println("No cards in play yet.");
            return;
        }

        System.out.println("Cards in play:");

        //pile numbers
        for (int i = 0; i < piles.size(); i++) {
            System.out.printf("%-4d", i + 1);
        }
        System.out.println();

        //actual top cards for piles
        for (Pile pile : piles) {
            System.out.printf("%-4s", pile.topCardToString());
        }
        System.out.println();
    }

    //method that try to combine two piles.
    private boolean combinePiles(int sourceIndex, int targetIndex) {
        if (sourceIndex < 0 || sourceIndex >= piles.size() ||
                targetIndex < 0 || targetIndex >= piles.size()) {
            return false;
        }

        Pile sourcePile = piles.get(sourceIndex);
        Pile targetPile = piles.get(targetIndex);

        AllCards sourceCard = sourcePile.peekTopCard();
        AllCards targetCard = targetPile.peekTopCard();

        if (sourceCard == null || targetCard == null) {
            return false;
        }

        if (sourceCard.matchAbility(targetCard)) {
            targetPile.addPile(sourcePile);
            piles.remove(sourceIndex);
            renewPileNumbers();
            return true;
        }

        return false;
    }

    //makes a move to combine the last pile with the previous one if possible
    public boolean moveLastPileToPrevious() {
        if (piles.size() < 2) {
            System.out.println("Not enough piles to make this move");
            return false;
        }

        int lastIndex = piles.size() - 1;
        int previousIndex = lastIndex - 1;

        boolean success = combinePiles(lastIndex, previousIndex);

        if (success) {
            System.out.println("Moved pile " + (lastIndex + 1) + " onto pile " + (previousIndex + 1));
            return true;
        } else {
            System.out.println("Cannot combine these piles as cards not compatible");
            return false;
        }
    }

    //makes a move to combine the last pile with the pile three positions back if possible, which is actually as a combine cards between which land two other cards
    public boolean moveLastPileOverThree() {
        if (piles.size() < 4) {
            System.out.println("Not enough piles to make this move");
            return false;
        }

        int lastIndex = piles.size() - 1;
        int targetIndex = lastIndex - 3;

        boolean success = combinePiles(lastIndex, targetIndex);

        if (success) {
            System.out.println("Moved pile " + (lastIndex + 1) + " onto pile " + (targetIndex + 1));
            return true;
        } else {
            System.out.println("Cannot combine these piles as cards not compatible");
            return false;
        }
    }

    //amalgamates two piles in the middle if allowed possible
    public boolean amalgamatePiles(int sourcePileNum, int targetPileNum) {
        int sourceIndex = sourcePileNum - 1;
        int targetIndex = targetPileNum - 1;

        if (sourceIndex < 0 || sourceIndex >= piles.size() ||
                targetIndex < 0 || targetIndex >= piles.size()) {
            System.out.println("Invalid pile numbers");
            return false;
        }

        // cannot amalgamate a pile onto itself
        if (sourceIndex == targetIndex) {
            System.out.println("Cannot amalgamate a pile onto itself");
            return false;
        }

        // check if piles are adjacent or have exactly two piles between them
        int distance = Math.abs(sourceIndex - targetIndex);

        if (distance != 1 && distance != 3) {
            System.out.println("Piles must be same suit,rank as previous or have exactly two piles between them");
            return false;
        }

        boolean success = combinePiles(sourceIndex, targetIndex);

        if (success) {
            System.out.println("Moved pile " + sourcePileNum + " onto pile " + targetPileNum);
            return true;
        } else {
            System.out.println("Cannot combine these piles as cards not compatible");
            return false;
        }
    }

    //one move automatically
    public boolean playOnce() {
        // Check for two-pile jumps first
        for (int i = 0; i < piles.size() - 3; i++) {
            if (combinePiles(i + 3, i)) {
                System.out.println("Auto-move: Combined piles with a two-pile jump, between compatible cards");
                return true;
            }
        }

        // Check for adjacent pile moves
        for (int i = 0; i < piles.size() - 1; i++) {
            if (combinePiles(i + 1, i)) {
                System.out.println("Auto-move: Combined adjacent piles.");
                return true;
            }
        }

        System.out.println("No moves available");
        return false;
    }

    //play the game automatically multiple times.
    public void playMultipleTimes(int times) {
        int movesMade = 0;

        for (int i = 0; i < times; i++) {
            boolean moveMade = playOnce();
            if (moveMade) {
                movesMade++;
                cardsInPlay();
            } else {
                break;
            }
        }

        System.out.println("Made " + movesMade + " moves automatically.");
    }


    //top ten results
    public void showTopResults() {
        List<GameResult> topResults = resultManager.getTopResults(10);

        System.out.println("__________TOP 10 RESULTS_____________");
        System.out.println("Player               Piles      Date");
        System.out.println("_____________________________________");

        if (topResults.isEmpty()) {
            System.out.println("No results yet");
        } else {
            for (GameResult result : topResults) {
                System.out.println(result);
            }
        }

        System.out.println("_____________________________________");
    }

    //end the game and saves the result
    public void endGame() {
        if (!piles.isEmpty()) {
            System.out.println("Game ended with " + piles.size() + " piles remaining.");
            resultManager.addResult(playerName, piles.size());
        }
    }
}