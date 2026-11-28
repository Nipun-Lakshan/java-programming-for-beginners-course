public class Practice01 {

    public static void main(String[] args) {

        // Create an Array representing Planets in the Solar System
        String[] planets = { "Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune" };

        // Using Basic For-Loop to Iterate through All Planets
        for (int i = 0; i < planets.length; i++) {
            System.out.println("Visiting planet: " + planets[i]);
        }
        System.out.println();

        // Use Enhanced For-Loop to visit each planet and print its name
        for (String planet : planets) {
            System.out.println("Visiting planet: " + planet);
        }

    }

}
