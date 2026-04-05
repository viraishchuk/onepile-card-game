import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main class
 * command-line interface for the Onepile game
 * @author Vira Ishchuk
 * @version 18/04/2025
 */

public class OnePileGame {
    private final Game game;
    private final Scanner scanner;

    public OnePileGame() {
        scanner = new Scanner(System.in);
        System.out.println("Hello, lets start Onepile game ");
        System.out.print("Please enter your name: ");
        String playerName = scanner.nextLine().trim();

        game = new Game(playerName);
        System.out.println("Your name was saved " + playerName);
    }


    //main method to start the game
    public static void main(String[] args) {
        OnePileGame game = new OnePileGame();
        game.runGame();
    }

    /** Displays the main menu options. */
    public void showMenu() {
        System.out.println("MENU");
        System.out.println("1. Show the full pack");
        System.out.println("2. Shuffle the cards");
        System.out.println("3. Deal a card");
        System.out.println("4. Move last pile onto previous one");
        System.out.println("5. Make a move, move last pile back over two piles");
        System.out.println("6. Amalgamate piles in the middle");
        System.out.println("7. Show all cards in play");
        System.out.println("8. Play for me once");
        System.out.println("9. Play for me multiple times");
        System.out.println("10. Show top ten results");
        System.out.println("11. Quit the game");
        System.out.print("Enter your choice (1-11): ");
    }

    //read user input and activate corresponding action
    public void runGame() {
        boolean running = true;

        do {
            showMenu();

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        game.showFullPack();
                        break;
                    case 2:
                        game.shuffleDeck();
                        break;
                    case 3:
                        game.dealCard();
                        // Check if the card is a Joker
                        if (game.getLastDrawnCardJoker()) {
                            game.jokerReshuffle();
                        }
                        break;
                    case 4:
                        game.moveLastPileToPrevious();
                        game.cardsInPlay();
                        break;
                    case 5:
                        game.moveLastPileOverThree();
                        game.cardsInPlay();
                        break;
                    case 6:
                        amalgamate();
                        break;
                    case 7:
                        game.cardsInPlay();
                        break;
                    case 8:
                        game.playOnce();
                        game.cardsInPlay();
                        break;
                    case 9:
                        playMultiple();
                        break;
                    case 10:
                        game.showTopResults();
                        break;
                    case 11:
                        running = quit();
                        break;
                    default:
                        System.out.println("Invalid choice.Please enter again a number between 1 and 11");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number");
                scanner.nextLine(); // Consume invalid input
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (running);
    }

    //amalgamate piles operation
    private void amalgamate() {
        game.cardsInPlay();

        try {
            System.out.print("Enter source pile number: ");
            int sourcePileNum = scanner.nextInt();

            System.out.print("Enter target pile number: ");
            int targetPileNum = scanner.nextInt();

            scanner.nextLine();

            game.amalgamatePiles(sourcePileNum, targetPileNum);
            game.cardsInPlay();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter valid pile numbers");
            scanner.nextLine();
        }
    }

    //multiple times operation
    private void playMultiple() {
        try {
            System.out.print("How many times would you like to play? ");
            int times = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (times <= 0) {
                System.out.println("Please enter a positive number.");
                return;
            }

            game.playMultipleTimes(times);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number");
            scanner.nextLine(); // Consume invalid input
        }
    }

    //quit operation
    private boolean quit() {
        System.out.print("Quit? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("y") || response.equals("yes")) {
            game.endGame();
            System.out.println("End of the game ");
            return false;
        }

        return true;
    }
}