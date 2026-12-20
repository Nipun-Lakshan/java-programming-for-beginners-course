public class Practice13 {

    public static void main(String[] args) {

        // Population of Two Galaxies
        int galaxyOnePopulation = 1_000_000;
        int galaxyTwoPopulation = 2_000_000;

        // Find which galaxy population is greater.
        String greatestPopulation = String.valueOf(Math.max(galaxyOnePopulation, galaxyTwoPopulation));
        String concatenatedString = greatestPopulation.concat(" is the greater population.");
        System.out.println("The galaxy with a greater population has " + concatenatedString);

        // Finding the distance to the Andromeda galaxy in light-years as a String.
        double andromedaDistance = 2.537e6;
        String distanceText = String.valueOf(andromedaDistance);

        // Create an information string.
        String info = "The Andromeda galaxy is " + distanceText.concat(" million light years.");
        System.out.println(info);

    }

}