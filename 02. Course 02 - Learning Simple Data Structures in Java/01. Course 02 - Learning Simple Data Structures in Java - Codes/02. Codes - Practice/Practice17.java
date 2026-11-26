import java.util.HashMap;

public class Practice17 {

    public static void main(String[] args) {
        
        HashMap<String, String> spaceshipRoles = new HashMap<>();
        
        spaceshipRoles.put("Zoe", "Pilot");
        spaceshipRoles.put("Jayne", "Mercenary");
        spaceshipRoles.put("Kaylee", "Mechanic");
        System.out.println("Kaylee's role: " + spaceshipRoles.get("Kaylee"));
        System.out.println("Do we have a Doctor? " + spaceshipRoles.containsValue("Doctor"));
        
    }
    
}