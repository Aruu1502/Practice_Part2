import java.util.ArrayList;
import java.util.Arrays;

public class fff {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>(
                Arrays.asList("Alice", null, "Bob", "John", null, "Eva")
        );

        // Удаляем все null значения
        students.removeIf(s -> s == null);

        System.out.println(students);
    }
}