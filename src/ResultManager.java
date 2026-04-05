import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * ResultManager class manages game results and save/load from file
 * @author Vira Ishchuk
 * @version 18/04/2025
 */

public class ResultManager {
    private static final String RESULTS_FILE = "game_results.txt";
    private final List<GameResult> results;

    //creates a new result manager and loads existing results from file
    public ResultManager() {
        results = new ArrayList<>();
        loadResults();
    }

    /**
     * Add a new game result
     *
     * @param playerName
     * @param remainingPiles
     */
    public void addResult(String playerName, int remainingPiles) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        GameResult result = new GameResult(playerName, remainingPiles, timestamp);
        results.add(result);
        appendResultToFile(result);
    }


    public List<GameResult> getTopResults(int n) {
        Collections.sort(results);
        return results.subList(0, Math.min(n, results.size()));
    }

    //loads results from the file
    private void loadResults() {
        try (BufferedReader reader = new BufferedReader(new FileReader(RESULTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 3);
                if (parts.length == 3) {
                    results.add(new GameResult(parts[0], Integer.parseInt(parts[1]), parts[2]));
                }
            }
        } catch (FileNotFoundException e) {
            // create file (file do not exist yet)
            try {
                new File(RESULTS_FILE).createNewFile();
            } catch (IOException ioe) {
                System.err.println("Could not create results file: " + ioe.getMessage());
            }
        } catch (IOException e) {
            System.err.println("Error loading results: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing results file: " + e.getMessage());
        }
    }

    //append result to the file
    private void appendResultToFile(GameResult result) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESULTS_FILE, true))) {
            writer.write(result.toCsvString());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error saving result: " + e.getMessage());
        }
    }
}