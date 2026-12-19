public class Practice06 {

    // Function to calculate and return the total cost
    static int calculateTotalCost(int itemCost, int noOfItems) {

        return itemCost * noOfItems;

    }

    // Procedure to display the number of cookies baked
    static void printNoOfCookiesBakes(int noOfCookies) {

        System.out.println("Total Number of Cookies: " + noOfCookies);

    }

    public static void main(String[] args) {

        // Calculate and print the total cost of 3 cakes at $10 each
        System.out.println("Total Cost: $" + calculateTotalCost(10, 3));

        // Display the number of cookies baked
        printNoOfCookiesBakes(15);

    }

}