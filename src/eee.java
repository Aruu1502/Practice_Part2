import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class eee {
    public static void main(String[] args) {

        ArrayList<String> days = new ArrayList<>(
                Arrays.asList("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
        );

        Collections.rotate(days, 2);

        System.out.println(days);
    }
}