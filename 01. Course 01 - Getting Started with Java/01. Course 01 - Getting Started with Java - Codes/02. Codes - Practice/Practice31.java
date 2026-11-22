public class Practice31 {

    public static void main(String[] args) {

        int cloudCoveragePercentage = 30; // Amount of cloud cover expected

        if (cloudCoveragePercentage < 20) { // check if the coverage percentage is less than 20
            System.out.println("Clear Skies");

        } else if (cloudCoveragePercentage < 50) { // check if the coverage percentage is less than 50
            System.out.println("Partly Cloudy Skies");

        } else {
            System.out.println("Too Cloudly Skies");
        }

    }

}