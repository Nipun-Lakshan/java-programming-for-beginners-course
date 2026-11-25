import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayLists {

    @SuppressWarnings("unused")
    public static void main(String[] args) {

        // 01. Creating an ArrayList in Java
        List<Integer> crewMembers = new ArrayList<>(); // Creating an Empty List
        List<Integer> members = Arrays.asList(1, 2, 3, 4, 5); // Creating a Pre-Defined List

        // 02. Accessing Elements in an ArrayList
        crewMembers.add(101); // Add a crew member
        crewMembers.add(102); // Add another crew member

        System.out.println(crewMembers.get(0)); // Output: 101. Retrieves the first crew member
        System.out.println(crewMembers.size()); // Output: 2. Finds the total number of crew members
        System.out.println(crewMembers); // Output: [101, 102]

        crewMembers.remove(1); // Removing the 2nd element
        System.out.println(crewMembers); // Output: [101]

        // 03. Multidimensional ArrayLists in Java
        
        // Step 1: Create the inner ArrayLists
        List<String> pilots = new ArrayList<>(); // First group, the pilots
        pilots.add("Sarah");
        pilots.add("James");
        pilots.add("John");

        List<String> engineers = new ArrayList<>(); // Second group, the engineers
        engineers.add("Nina");
        engineers.add("Tom");

        // Step 2: Add these groups to an outer ArrayList
        List<List<String>> crewGroups = new ArrayList<>(); // The crew groups
        crewGroups.add(pilots); // Adding the pilot group
        crewGroups.add(engineers); // Adding the engineer group

        // Let's see our crew groupings
        System.out.println(crewGroups); // Output: [[Sarah, James, John], [Nina, Tom]]

    }

}