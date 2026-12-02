public class Practice23 {

    public static void main(String[] args) {

        // A tiny merry-go-round loop:
        for (int rideNumber = 1; rideNumber <= 10; rideNumber++) {
            
            
            if (rideNumber == 7 || rideNumber == 8) {
                continue; // Skips Ride Number 7 and 8
            }
            
            if (rideNumber == 9) {
                System.out.println("Ride " + rideNumber + " is so fun, let's end on a high note!");
                break; // Stops Ride Number 9
            }
            
            System.out.println("Enjoying ride number: " + rideNumber);
            
        }

    }
    
}