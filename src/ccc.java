import java.util.ArrayList;
import java.util.Arrays;

public class ccc {
    public static void main(String[] args) {

        ArrayList<String> words = new ArrayList<>(
                Arrays.asList("apple", "banana", "orange", "grape")
        );

        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);

            word = word.replaceAll("[AEIOUaeiou]", "*");
            words.set(i, word);
        }

        System.out.println(words);
    }
}
