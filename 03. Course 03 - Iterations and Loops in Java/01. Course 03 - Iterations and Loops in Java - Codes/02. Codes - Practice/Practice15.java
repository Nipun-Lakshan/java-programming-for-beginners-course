public class Practice15 {

    public static void main(String[] args) {

        // Set an array of temperatures during the week.
        int temperatures[] = { 25, 22, 28, 23, 28, 27, 19 };

        // Use a for loop to go through each day of the week
        for (int i = 0; i < temperatures.length; i++) {

            // Use an if-else statement to check if the temperature is too high for
            // exploration
            // Let's assume the temperature is too high if it's more than 24 degrees Celsius
            if (temperatures[i] > 24) {
                // Print the day and whether it's too hot or suitable for exploration
                System.out.println("Day " + (i + 1) + " : It's too hot! Not suitable for exploration!");
            } else {
                System.out.println("Day " + (i + 1) + " : It's not too hot! Suitable for exploration!");
            }

        }

    }

}