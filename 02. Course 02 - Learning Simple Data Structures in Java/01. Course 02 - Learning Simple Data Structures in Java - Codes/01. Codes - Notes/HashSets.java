import java.util.HashSet;

public class HashSets {

    public static void main(String[] args) {

        // 01. Constructing a HashSet
        HashSet<String> spaceObjects = new HashSet<>();
        spaceObjects.add("Asteroid");
        spaceObjects.add("Meteor");
        spaceObjects.add("Comet");
        // Output: [Asteroid, Comet, Meteor]
        System.out.println(spaceObjects);

        // Adding a Duplicate Element
        spaceObjects.add("Meteor");
        // Output: [Asteroid, Comet, Meteor]
        System.out.println(spaceObjects);

        // 02. Accessing Elements in a HashSet
        boolean isCometPresent = spaceObjects.contains("Comet");
        // Output: "Is Comet present in the set? true"
        System.out.println("Is Comet present in the set? " + isCometPresent);

        // 03. Inspecting HashSet Properties
        HashSet<String> spaceObjects1 = new HashSet<>();
        spaceObjects1.add("Asteroid");
        spaceObjects1.add("Meteor");
        spaceObjects1.add("Comet");

        System.out.println("Is Comet present in the set? " + spaceObjects1.contains("Comet"));
        // Output: "Is Comet present in the set? true"
        spaceObjects.remove("Comet");
        System.out.println("Is Comet present in the set? " + spaceObjects1.contains("Comet"));
        // Output: "Is Comet present in the set? false"

        System.out.println("Is set empty? " + spaceObjects1.isEmpty()); // Output: "Is set empty? false"
        System.out.println(spaceObjects1.size()); // Output: 2

    }

}