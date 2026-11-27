import java.util.HashSet;

public class Practice22 {

    public static void main(String[] args) {

        HashSet<String> planets = new HashSet<>();

        planets.add("Earth");
        planets.add("Mars");
        planets.add("Venus");
        planets.add("Venus"); // Duplicates are not allowed!

        System.out.println("Number of unique planets: " + planets.size());
        System.out.println("Unique planets: " + planets);
        System.out.println(planets.contains("Earth"));

    }

}