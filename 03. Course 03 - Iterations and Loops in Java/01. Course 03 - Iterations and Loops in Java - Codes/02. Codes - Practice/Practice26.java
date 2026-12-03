public class Practice26 {
    
    public static void main(String[] args) {
        
        // Create a loop for the amusement park rides from 1 to 10
        for(int i = 0; i < 10; i++){

            if(i == 5){
                // Skip ride #6, it's under maintenance right now
                System.out.println("Skipped! It's under maintenance!");
                continue;
            }
            
            // Print out the ride numbers that visitors enjoy on the way
            System.out.println("Let's go on Ride : 0" + (i+1));

            if(i == 8){
                // End your trip early when reaching ride #9
                System.out.println("Enough for Now! Let's end the rides");
                break;
            }
            
        }
        
    }
    
}