import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class HighScoreManager {
    static HighScoreList scoreList = new HighScoreList();

    public static void loadFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line = br.readLine()) != null) {
                String name = line.replaceAll("[^A-Za-z ]", "").trim();
                int score = Integer.parseInt(line.replaceAll("[^0-9]", ""));
                scoreList.insert(name, score);
            }
        } catch (IOException e) {
            System.out.println("High score file could not be loaded.");
        }
    }

    public static void update(String name, int score) {
        scoreList.insert(name, score);
    }

    public static void showScores() {
        System.out.println("=== HIGH SCORES ===");
        scoreList.print();
    }

    public static void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(filename)) {
            HighScoreNode current = scoreList.head;
            while (current != null) {
                pw.printf("%-15s %d\n", current.name, current.score);
                current = current.next;
            }
        } catch (IOException e) {
            System.out.println("Error saving high scores.");
        }
    }
}
