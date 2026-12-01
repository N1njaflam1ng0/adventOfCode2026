package first;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class first {
    private HashMap<String, Integer> map;
    
    public first() {
        this.map = new HashMap<>();
    }


    public void fillMapFromFile(String path) {
        try {
            File file = new File(path);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                this.map.merge(line, 1, Integer::sum);
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }


    public int HighestValues() {
        return this.map.entrySet().stream().sorted(HashMap.Entry.<String, Integer>comparingByValue().reversed()).limit(3).mapToInt(e -> Integer.parseInt(e.getKey())).reduce(1, (a, b) -> a * b);
    }

    public int LowestValues() {
        return this.map.entrySet().stream().sorted(HashMap.Entry.<String, Integer>comparingByValue()).limit(3).mapToInt(e -> Integer.parseInt(e.getKey())).reduce(1, (a, b) -> a * b);
    }
}
