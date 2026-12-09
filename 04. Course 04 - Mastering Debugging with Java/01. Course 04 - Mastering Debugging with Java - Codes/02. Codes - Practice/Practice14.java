public class Practice14 {

    public static void main(String[] args) {

        try {
            int[] starCoordinates = {100, 200, 300};
            System.out.println("The third star is at position: " + starCoordinates[2]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Attempted to travel beyond galaxy limits!");

        } finally {
            System.out.println("Navigation systems recalibrated. Ready for the next adventure!");
            
        }
        
    }
    
}