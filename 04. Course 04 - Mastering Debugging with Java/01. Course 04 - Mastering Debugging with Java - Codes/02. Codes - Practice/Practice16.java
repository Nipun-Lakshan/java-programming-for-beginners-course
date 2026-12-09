public class Practice16 {

    public static void main(String[] args) {

        int[] spaceRocks = { 3, 7, 5 };

        // Implement a try block to attempt accessing an index of the `spaceRocks` array
        try {
            System.out.println("Third Space Rock Name: " + spaceRocks[3]);
        } // Catch the potential ArrayIndexOutOfBoundsException thrown
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error Found!");
        } // Add a 'finally' block that logs a message regardless of the exception outcome
        finally {
            System.out.println("End of Programme!");
        }
    }

}