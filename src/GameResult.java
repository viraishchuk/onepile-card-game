/**
 * showing result of a completed game
 *  @author Vira Ishchuk
 *  @version 18/04/2025
 */

public class GameResult implements Comparable<GameResult> {
    private final String playerName;
    private final int remainingPiles;
    private final String timestamp;

    //Creates a new game result with this parameters
    public GameResult(String playerName, int remainingPiles, String timestamp) {
        this.playerName = playerName;
        this.remainingPiles = remainingPiles;
        this.timestamp = timestamp;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getRemainingPiles() {
        return remainingPiles;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public int compareTo(GameResult other) {
        // sort by remaining piles
        return Integer.compare(this.remainingPiles, other.remainingPiles);
    }

    @Override
    public String toString() {
        return String.format("%-20s %3d piles    %s", playerName, remainingPiles, timestamp);//20 characters /3 digits
    }

    public String toCsvString() {
        return playerName + "," + remainingPiles + "," + timestamp;
    }
}