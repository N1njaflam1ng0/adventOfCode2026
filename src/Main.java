import first.first;
import day2.day2;

public class Main {

    
    public static void main(String[] args) {

        //day1();
        day2();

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
    
}
