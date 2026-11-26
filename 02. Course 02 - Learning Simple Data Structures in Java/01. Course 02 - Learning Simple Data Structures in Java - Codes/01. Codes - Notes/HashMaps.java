import java.util.HashMap;

public class HashMaps {

    public static void main(String[] args) {

        // 01. Creating HashMaps in Java
        HashMap<String, Integer> spaceshipCrews = new HashMap<>();
        System.out.println(spaceshipCrews); // Prints out: {}

        // 02. Managing Key Value Pairs in HashMaps
        HashMap<String, Integer> spaceshipCrew = new HashMap<>();
        spaceshipCrew.put("Captain", 35); // Assigning age 35 for key "Captain"
        spaceshipCrew.put("Engineer", 30); // Assigning age 30 for key "Engineer"
        spaceshipCrew.put("Navigator", 32); // Assigning age 32 for key "Navigator"
        System.out.println(spaceshipCrew); // Outputs {Captain=35, Engineer=30, Navigator=32}

        spaceshipCrew.put("Engineer", 28); // Replaces the age of Engineer to 28
        spaceshipCrew.remove("Navigator"); // Removes Navigator key (and its value too)
        System.out.println(spaceshipCrew); // Outputs {Captain=35, Engineer=28}

        // 03. Accessing Values in HashMaps
        HashMap<String, Integer> spaceshipCrew1 = new HashMap<>();
        spaceshipCrew1.put("Captain", 35);
        spaceshipCrew1.put("Engineer", 30);
        System.out.println("Engineer age: " + spaceshipCrew1.get("Engineer")); // Outputs: "Engineer age: 30"
        System.out.println("Artist age: " + spaceshipCrew1.get("Artist")); // Outputs: "Artist age: null"
        System.out.println("Artist age or default: " + spaceshipCrew1.getOrDefault("Artist", 0));

        // 04. HashMap Properties and Methods
        HashMap<String, Integer> spaceshipCrew2 = new HashMap<>();
        spaceshipCrew2.put("Captain", 35);
        spaceshipCrew2.put("Engineer", 30);
        System.out.println("Crew size: " + spaceshipCrew2.size()); // Outputs: "Crew size: 2"
        System.out.println("Do we have a Navigator? " + spaceshipCrew2.containsKey("Navigator"));
        // Outputs: "Do we have a Navigator? false"
    }

}