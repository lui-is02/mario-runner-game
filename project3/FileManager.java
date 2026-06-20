package project3;
import java.io.*;
import java.util.*;
class FileManager {
    static String FILE = "history.txt";
    public static void save(String line) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(line + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static List<String> load() {
        List<String> lines = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(FILE))) {
            while (sc.hasNextLine()) {
                lines.add(sc.nextLine());
            }
        } catch (Exception e) {
        }
        return lines;
    }
}