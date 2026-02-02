import java.util.ArrayList;
import java.util.Arrays;

public class hhh {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>(
                Arrays.asList("Apple", "Banana", "Kiwi", "Orange")
        );

        for (int i = 0; i < fruits.size(); i++) {
            fruits.set(i, String.valueOf(fruits.get(i).length()));
        }

        System.out.println(fruits);
    }
}