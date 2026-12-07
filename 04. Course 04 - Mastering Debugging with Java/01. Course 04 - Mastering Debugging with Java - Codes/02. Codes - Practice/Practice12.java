public class Practice12 {

    public static void main(String[] args) {

        // Array representing the approximate number of moons for each planet
        int[] moonsForEachPlanet = { 0, 0, 1, 2, 79, 82, 27, 14 };
        int totalMoons = 0;

        // Loop to sum the moons for each planet
        for (int moonCount : moonsForEachPlanet) {
            totalMoons += moonCount;
        }

        // Output total moons in the solar system
        System.out.println("Total moons in the solar system: " + totalMoons);

    }

}