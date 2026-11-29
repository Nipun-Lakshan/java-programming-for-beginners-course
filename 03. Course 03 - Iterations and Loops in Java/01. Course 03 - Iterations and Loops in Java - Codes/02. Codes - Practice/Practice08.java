public class Practice08 {
    
    public static void main(String[] args) {
        
        int fuelLevel = 5;
        
        do {
            System.out.println("Current fuel level: " + fuelLevel + " units.");
            fuelLevel--;
        } while (fuelLevel > 0); 

        int astronautsToBoard = 3;
        
        while (astronautsToBoard > 0) {
            System.out.println(astronautsToBoard + " astronauts remaining to board.");
            astronautsToBoard--;
        }
        
    }
    
}