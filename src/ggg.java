import java.util.ArrayList;
import java.util.Arrays;

public class ggg {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>(
                Arrays.asList("Avatar", "Inception", "Up", "The Godfather", "Joker")
        );

        String largest = "";
        String secondLargest = "";

        for (String movie : movies) {
            if (movie.length() > largest.length()) {
                secondLargest = largest;
                largest = movie;
            } else if (movie.length() > secondLargest.length() && !movie.equals(largest)) {
                secondLargest = movie;
            }
        }

        System.out.println("Second largest: " + secondLargest);
    }
}