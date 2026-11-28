public class Practice05 {

    public static void main(String[] args) {

        // Create an array with the names of the planets of our solar system
        String[] planets = { "Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune" };

        // Use a basic for loop to print the name of each planet in reversed order
        for (int i = (planets.length - 1); i >= 0; i--) {
            System.out.println("Exploring the planet: " + planets[i]);
        }

    }

}