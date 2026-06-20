package project3;
import javax.swing.*;

import java.util.List;
public class RunnerGame {
    public static void main(String[] args) {
        List<String> history = FileManager.load();
        System.out.println("===== Game History =====");
        for (String line : history) {
            System.out.println(line);
        }
        int highestScore = 0;
        for (String line : history) {
            try {
                int idx = line.indexOf("Obstacles: ");
                if (idx != -1) {
                    int val = Integer.parseInt(line.substring(idx + 11).trim());
                    if (val > highestScore) {
                        highestScore = val;
                    }
                }
            } catch (NumberFormatException ignored) {}
        }
        if (!history.isEmpty()) {
            System.out.println("===== Highest Score History =====");
            System.out.println("Best obstacles dodged: " + highestScore);
        }
        JFrame frame = new JFrame("Runner Game");
        GamePanel panel = new GamePanel();
        frame.add(panel);
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}