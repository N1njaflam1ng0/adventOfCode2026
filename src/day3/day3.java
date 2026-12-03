package day3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class day3 {
    private String[][] ForestArray;
    private String filePath;

    public day3 (String filePath) {
        this.filePath = filePath;
        boolean arrayCreated = false;
        try {
            Scanner scanner = new Scanner(filePath);
            File file = new File(filePath);
            scanner = new Scanner(file);
            int y = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("");
                if (!arrayCreated) {
                    this.ForestArray = new String[parts.length][parts.length];
                    arrayCreated = true;
                }
                for (int i = 0; i < parts.length; i++) {
                    this.ForestArray[y][i] = parts[i];
                }
                y++;
                IO.println(y);
            }
            for (int i = 0; i < this.ForestArray.length; i++) {
                for (int j = 0; j < this.ForestArray.length; j++) {
                    IO.print(this.ForestArray[i][j]);
                }
                IO.println("");
            }
            scanner.close();
        } catch (Exception e) {
            IO.println("An error occurred.");
            e.printStackTrace();
        }
        // IO.println(ForestArray.length);
    }


    public int getTreeCount() {
        int squareCount = 0;
        int rows = ForestArray.length;
        int cols = ForestArray[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!ForestArray[i][j].equals("#")) continue;          

                for (int d = 1; i + d < rows && j + d < cols; d++) {   
                    if (ForestArray[i][j + d].equals("#") &&           
                        ForestArray[i + d][j].equals("#") &&          
                        ForestArray[i + d][j + d].equals("#")) {       
                        squareCount++;
                    }
                }
            }
        }
        return squareCount;
    }

    private boolean isTree(int r, int c) {
        return r >= 0 && r < ForestArray.length
            && c >= 0 && c < ForestArray[r].length
            && "#".equals(ForestArray[r][c]);
    }

    public int getTreeCountRotated() {
        int squareCount = 0;
        int rows = ForestArray.length;
        int cols = ForestArray[0].length;
        int max = Math.max(rows, cols);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!isTree(i, j)) continue;
                for (int dr = 0; dr < max; dr++) {
                    for (int dc = 1; dc < max; dc++) {
                        if (isTree(i + dr, j + dc) &&              
                            isTree(i + dr + dc, j + dc - dr) &&     
                            isTree(i + dc, j - dr)) {         
                            squareCount++;
                        }
                    }
                }
            }
        }
        return squareCount;
    }
}
