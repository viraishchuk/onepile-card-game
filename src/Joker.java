/**
 * Joker card
 * @author Vira Ishchuk
 * @version 18/04/2025
 */


public class Joker extends AllCards {

    //new joker card
    public Joker() {
    }

    @Override
    public boolean matchAbility (AllCards other) {
        return false; // Jokers can not combine with any card
    }

    @Override
    public String toString() {
        return "J"; // symbol of a joker
    }
}
