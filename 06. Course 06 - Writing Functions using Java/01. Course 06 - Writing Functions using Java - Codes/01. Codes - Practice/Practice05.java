public class Practice05 {

    // Define a function to calculate and return the total price of baking goods.
    static int cakesPrice(int itemCount, int pricePerItem) {

        return (itemCount * pricePerItem);

    }

    // Input parameters: itemCount, pricePerItem

    public static void main(String[] args) {

        // Task to calculate the total cost of cakes
        int cakesCount = 3;
        int pricePerCake = 15;

        // Call your function here to calculate the total price for cakes, given the
        // quantity and price per cake.
        System.out.println("Total price for cakes: $" + cakesPrice(cakesCount, pricePerCake));

    }

}