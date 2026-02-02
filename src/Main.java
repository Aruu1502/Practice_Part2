import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> countries1 = new ArrayList<>(
                Arrays.asList("Kyrgyzstan", "Kazakhstan", "Uzbekistan", "Tajikistan")
        );

        ArrayList<String> countries2 = new ArrayList<>(
                Arrays.asList("Kazakhstan", "Russia", "Uzbekistan", "China")
        );

        ArrayList<String> commonCountries = new ArrayList<>();

        for (String country : countries1) {
            if (countries2.contains(country)) {
                commonCountries.add(country);
            }
        }

        System.out.println("Common elements: " + commonCountries);
    }
}