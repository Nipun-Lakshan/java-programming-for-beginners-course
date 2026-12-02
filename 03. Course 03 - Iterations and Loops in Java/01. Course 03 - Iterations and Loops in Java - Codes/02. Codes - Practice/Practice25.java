public class Practice25 {
    
    public static void main(String[] args) {
        
        for (int i = 1; i <= 4; i++) {
            
            for (int j = 1; j <= 4; j++) {
                
                // Add a condition and control statement to skip the rest of the loop when i = j.
                if(i == j){
                    continue;
                }

                System.out.print(i + "" + j + " ");

            }

            System.out.println(); // Move to next line
            
        }

    }
    
}