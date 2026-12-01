import first.first;


public class Main {

    
    public static void main(String[] args) {

        first f = new first();
        f.fillMapFromFile("src/data/numberFirst.txt");
        IO.println(f.HighestValues());
        IO.println(f.LowestValues());
    }

    
}
