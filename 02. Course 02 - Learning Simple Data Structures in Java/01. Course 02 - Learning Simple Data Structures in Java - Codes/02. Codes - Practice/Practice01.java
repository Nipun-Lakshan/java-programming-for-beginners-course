import java.util.Arrays;

public class Practice01 {

    public static void main(String[] args) {

        // Represents inventory for 5 sports
        int[] sportsInventory = { 7, 8, 10, 3, 6 };

        // Print out the whole array
        System.out.println("Sports Inventory: " + Arrays.toString(sportsInventory));

        // Print out the number of items for soccer balls (index 0)
        System.out.println("Soccer balls in inventory: " + sportsInventory[0]);

        // Finding and printing the total types of items in sports inventory
        int totalTypes = sportsInventory.length;
        System.out.println("Total types of sports items in the inventory: " + totalTypes);

    }

}