import java.util.HashMap;

public class Practice19 {

    public static void main(String[] args) {
        
        HashMap<String, String> crewRoles = new HashMap<>();
        
        crewRoles.put("Biologist", "Dr. Xenon");
        crewRoles.put("Astrophysicist", "Dr. Comet");
        
        // Handle non-existent keys using getOrDefault()
        String xenobiologist = crewRoles.getOrDefault("Xenobiologist", "User not Found!");
        System.out.println("Xenobiologist's name: " + xenobiologist);

    }
    
}