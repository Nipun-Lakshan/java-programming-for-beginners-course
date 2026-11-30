public class Practice11 {
    
    public static void main(String[] args) {
        
        for (int planet = 1; planet <= 5; planet++) {
            
            if (planet % 2 == 0) {
                System.out.println("Planet " + planet + " has water!");
            } 
            
            else {
                System.out.println("Planet " + planet + " is dry.");
            }

        }

    }
    
}