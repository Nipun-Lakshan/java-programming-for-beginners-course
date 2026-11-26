import java.util.HashMap;

public class Practice20 {
    
    public static void main(String[] args) {

        // Initialize a HashMap 
        HashMap <String, Integer> foodSupplies = new HashMap<>();
        
        // Add two items with their quantities
        foodSupplies.put("Milk Packets", 2);
        foodSupplies.put("Biscuits Packets", 2);
        
        // Print the current inventory
        System.out.println("Food Supplies Inventory: " + foodSupplies);
        
    }
    
}