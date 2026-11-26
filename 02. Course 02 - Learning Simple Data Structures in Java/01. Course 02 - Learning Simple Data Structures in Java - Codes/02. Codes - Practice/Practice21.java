import java.util.HashMap;

public class Practice21 {
    
    public static void main(String[] args) {

        // Initialize a HashMap to keep track of the crew members' roles and ages.
        HashMap<String, Integer> crewMembers = new HashMap<>();
        
        // Add a few crew members to the HashMap with their roles as keys and ages as values.
        crewMembers.put("Biologist", 25);
        crewMembers.put("Xenobiologist", 35);
        crewMembers.put("Navigator", 45);
        crewMembers.put("Biochemist", 37);

        // Print the overall size of the mission crew
        System.out.println("Size of the Mission Crew: " + crewMembers.size());
        
        // Retrieve and display the age of the Biochemist.
        System.out.println("Biochemist's Age: " + crewMembers.getOrDefault("Biochemist", 0));
        
    }
    
}