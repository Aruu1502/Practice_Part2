import java.util.ArrayList;
import java.util.Arrays;

public class aaa {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>(
                Arrays.asList("Anna", "Tom", "Alice", "Bob", "John", "Eva")
        );

        for (int i = names.size() - 1; i >= 0; i--) {
            if (names.get(i).length() % 2 == 0) {
                names.remove(i);
            }
        }

        System.out.println(names);
    }
}