public class Practice12 {

    // Method to calculate the diameter of a circle from its area
    static double diameterOfCircle(double area) {

        return 2 * Math.sqrt(area / Math.PI);

    }

    public static void main(String[] args) {

        double radius = 7.5;

        // First calculate the area
        double area = Math.PI * Math.pow(radius, 2);

        // Calculate the diameter using the area
        System.out.println("The diameter of a circle with area " + area
                + " is: " + diameterOfCircle(area));

    }

}