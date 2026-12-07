public class ExceptionHandling {

    public static void main(String[] args) {

        // 01. Diving into Java Exceptions - Array Index Out of Bounds Exception
        try {
            int[] myArray = new int[] { 1, 2, 3 };
            System.out.println(myArray[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(
                    "Caught a cosmic hurdle! Avoided an invalid array index access.\nError message: " + e.getMessage());
        }

        // 02. Finally Block - Ensuring Cleanup
        try {
            int[] myArray = new int[] { 1, 2, 3 };
            System.out.println(myArray[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught a cosmic hurdle! Avoided an invalid array index access.\n Error message: "
                    + e.getMessage());
        } finally {
            System.out.println("Ready for the next hurdle! This code always runs.");
        }

    }

}