package day2;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class day2 {
    private ArrayList<String> programArray;
    private String[] path = {"r", "o", "y", "g", "b", "v"};
    private int currentIndex = 0;

    public day2 () {
        this.programArray = new ArrayList<>();
    }


    public void createInputArray(String filePath) {
        try {
            File file = new File(filePath);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("");
                for (String part : parts) {
                    programArray.add(part);
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            IO.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public int getDistanceToNext(String nextColor, int currentIndex) {
        int distance = 0;
        for (int i = 0; i < path.length; i++) {
            if (path[i].equals(nextColor)) {
                if (i == currentIndex) {
                    distance = 6;
                    this.currentIndex = i;
                    return distance;
                }else if (i > currentIndex) {
                    distance = i - currentIndex;
                    this.currentIndex = i;
                    return distance;
                } else {
                    distance = path.length - currentIndex + i;
                    this.currentIndex = i;
                    return distance;
                }
            }
        }
        return -1;
    }

    public int lenghtOfProgram() {
        int acc = 0;
        for (String color : programArray) {
            acc += getDistanceToNext(color, currentIndex);
        }
        return acc;
    }

    public void maxDistanceProgram() {
        HashMap<String, Integer> colorCount = new HashMap<>();
        for (String color : programArray) {
            colorCount.put(color, colorCount.getOrDefault(color, 0) + 1);
        }   

        int rs = colorCount.getOrDefault("r", 0);
        int os = colorCount.getOrDefault("o", 0);
        int ys = colorCount.getOrDefault("y", 0);
        int gs = colorCount.getOrDefault("g", 0);
        int bs = colorCount.getOrDefault("b", 0);
        int vs = colorCount.getOrDefault("v", 0);
        ArrayList<String> newProgram = new ArrayList<>();

        for (int i = 0; i < rs; i++) {
            newProgram.add("r");
        }
        for (int i = 0; i < vs; i++) {
            newProgram.add("v");
        }
        for (int i = 0; i < bs; i++) {
            newProgram.add("b");
        }
        for (int i = 0; i < gs; i++) {
            newProgram.add("g");
        }
        for (int i = 0; i < ys; i++) {
            newProgram.add("y");
        }
        for (int i = 0; i < os; i++) {
            newProgram.add("o");
        }
        //IO.println(newProgram);
        this.programArray = newProgram;
    }

    public void setCurrentIndex(int index) {
        this.currentIndex = index;
    }

}