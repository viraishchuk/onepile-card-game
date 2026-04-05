/**
 * Abstract class to implement for all different types of cards in the game
 *
 * This class would be like a blueprint for card of different types - regular and joker
 * It is useful to use abstract class to keep other behaviour from classes (polymorphism)
 *
 * @author Vira Ishchuk
 * @version 18/04/2025
 */
public abstract class AllCards {
    public abstract String toString();
    public abstract boolean matchAbility(AllCards other); // Check if cards can be combined by number or suits
}
