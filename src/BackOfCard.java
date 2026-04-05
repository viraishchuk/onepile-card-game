/**
 * Back of the card
 *  @author Vira Ishchuk
 *  @version 18/04/2025
 */

public class BackOfCard extends AllCards{
    public BackOfCard() {}

    @Override
    public boolean matchAbility (AllCards other){
        return false;// it is not technically a card and it can not be combined
    }

    @Override
    public String toString(){
        return "B";
    }
}
