public class Practice35 {

    public static void main(String[] args) {

        String spaceExplorer = "Cosmo";
        int discoveredPlanets = 7;

        // Use the '+' operator to concatenate
        String report1 = spaceExplorer + " discovered " + discoveredPlanets + " planets.";

        String excitement = " This is amazing!";

        // Complete the following line to concatenate the excitement message
        String report2 = report1.concat(excitement);

        System.out.println(report2);

    }

}