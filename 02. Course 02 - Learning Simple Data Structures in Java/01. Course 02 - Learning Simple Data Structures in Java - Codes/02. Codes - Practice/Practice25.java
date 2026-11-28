import java.util.HashSet;

public class Practice25 {

    public static void main(String[] args) {

        HashSet<String> spaceObservations = new HashSet<>();

        spaceObservations.add("Planet");
        spaceObservations.add("Black Hole");
        spaceObservations.add("Galaxy");

        // Add another unique space object
        spaceObservations.add("Comet");

        // Print whether our HashSet contains the "Galaxy" element
        System.out.println("Is there a Galaxy? " + spaceObservations.contains("Galaxy"));

        // Print the size of our HashSet
        System.out.println("Size of Our Hashset : " + spaceObservations.size());

    }

}