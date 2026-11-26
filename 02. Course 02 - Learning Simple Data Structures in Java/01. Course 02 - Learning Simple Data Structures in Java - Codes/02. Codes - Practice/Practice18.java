import java.util.HashMap;

public class Practice18 {
    
    public static void main(String[] args) {
        
        HashMap<String, String> crewRoles = new HashMap<>();
        
        crewRoles.put("Biologist", "Zara");
        crewRoles.put("Geologist", "Li");
        crewRoles.put("Astronomer", "Omar");

        // Retrieve the value for the key "Pilot"
        System.out.println("Is there a Pilot? " + crewRoles.getOrDefault("Pilot", "Unknown role") + ".");
        System.out.println("The Biologist is " + crewRoles.get("Biologist") + ".");
        
    }
    
}