import first.first;
import day2.day2;
import day3.day3;

public class Main {

    
    public static void main(String[] args) {

        // day1();
        // day2();
        day3();

    }

    public static void day1() {
        first f = new first();
        f.fillMapFromFile("src/data/numberFirst.txt");
        IO.println(f.HighestValues());
        IO.println(f.LowestValues());
    }

    public static void day2() {
        day2 d = new day2();
        d.createInputArray("src/data/farmBotInput.txt");
        IO.println("Regular path: "+ d.lenghtOfProgram());
        d.maxDistanceProgram();
        d.setCurrentIndex(0);
        IO.println("Max distance path: "+ d.lenghtOfProgram());
    }

    public static void day3() {
        day3 d = new day3("src/data/TreeMap.txt");
        IO.println(d.getTreeCount());
        IO.println(d.getTreeCountRotated());
    }
    
}