import java.util.HashSet;

public class Practice26 {

    public static void main(String[] args) {

        // Create a HashSet to store unique space objects
        HashSet<String> spaceObjects = new HashSet<>();
        spaceObjects.add("Black Hole");
        spaceObjects.add("Nebula");
        spaceObjects.add("Quasar");

        // Remove Nebula space object from the set.
        spaceObjects.remove("Nebula");

        // Display whether the removed object is still in the set
        System.out.println("Is Nebula in Space Objects Set? " + spaceObjects.contains("Nebula"));

        // Print out the total count of unique space objects in your catalog
        System.out.println("Total Count of Unique Space Objects: " + spaceObjects.size());

    }

}