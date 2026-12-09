public class Practice13 {

    public static void main(String[] args) {

        // Represents the distance of planets in space units
        int[] planets = { 100, 200, 300 };

        try {
            // Trying to access the 4th planet, which does not exist
            int distance = planets[3];
            System.out.println("Distance: " + distance + " space units");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Oops! We have encountered an unknown planet.");

        } finally {
            // This code runs regardless of the exception
            System.out.println("Exploration complete. Returning to Earth.");

        }

    }

}