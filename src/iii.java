import java.util.ArrayList;
import java.util.Arrays;

public class iii {
    public static void main(String[] args) {

        ArrayList<String> dept1 = new ArrayList<>(
                Arrays.asList("Aruu", "Saikal")
        );

        ArrayList<String> dept2 = new ArrayList<>(
                Arrays.asList("Sanira", "Tylya")
        );

        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        departments.add(dept1);
        departments.add(dept2);

        System.out.println(departments);
    }
}
