import java.util.ArrayList;
import java.util.Arrays;

public class bbb {
    public static void main(String[] args) {

        ArrayList<String> songs = new ArrayList<>(
                Arrays.asList("Hello", "Sky", "Fire", "Rain", "Go")
        );

        String shortestSong = songs.get(0);

        for (String song : songs) {
            if (song.length() < shortestSong.length()) {
                shortestSong = song;
            }
        }

        System.out.println("Shortest song: " + shortestSong);
    }
}