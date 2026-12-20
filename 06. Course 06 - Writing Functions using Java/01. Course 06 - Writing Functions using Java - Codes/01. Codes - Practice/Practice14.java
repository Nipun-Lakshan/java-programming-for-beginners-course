public class Practice14 {

    public static void main(String[] args) {

        // Calculate the Area of a Square.
        double area = Math.pow(4.0, 2);

        // Determine the Greater Number of Galaxies Observed.
        int galaxyOnePopulation = 1_000_000;
        int galaxyTwoPopulation = 2_000_000;
        String greatestNumberOfGalaxies = String.valueOf(Math.max(galaxyOnePopulation, galaxyTwoPopulation));

        // Compute the side of a square using area.
        double sideOfSquare = Math.sqrt(area);

        // Print out the calculated values.
        System.out.println("Area of a Square When Side Length is 4.0 light-years : " + area);
        System.out.println("The highest number of galaxies observed is " + greatestNumberOfGalaxies);
        System.out.println("Area = 16 square light in years. Then side of Square is " + sideOfSquare);

    }

}