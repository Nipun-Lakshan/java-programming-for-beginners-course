public class Practice06 {
    
    public static void main(String[] args) {
        
        // Initialize a 2D array of integers named "sportsInventory" where the first sub-array stores
        // [0] - soccer balls, [1] - tennis rackets
        // Each array holds the quantity for different brands: [Nike, Adidas, Wilson]
        int[][] sportsInventory = { {40, 70, 0}, {25, 5, 10} };

        // Print the quantity of Nike soccer balls (1st element in the 1st sub-array)
        System.out.println("Quantity of Nike Soccer Balls: " + sportsInventory[0][0]);

        // Print the quantity of Wilson tennis rackets (3rd element in the 2nd sub-array) 
        System.out.println("Quantity of Wilson Tennis Rackets: " + sportsInventory[1][2]);  

    }
    
}