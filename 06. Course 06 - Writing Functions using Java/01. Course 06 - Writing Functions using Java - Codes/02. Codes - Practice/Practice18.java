public class Practice18 {

    // Create a function that doubles the integer number passed to it.
    static int doubleNumber(int number) {

        return (number * 2);

    }

    // Create a function that adds 7 to the integer number passed to it.
    static int add7(int number) {

        return (number + 7);

    }

    // Create a function `luckyNumber` that chains the doubling and adding seven
    // operations for a given integer number.
    static int luckyNumber(int number) {

        return add7(doubleNumber(number));
    }

    // Given `x`, the function should return `2 * x + 7`

    public static void main(String[] args) {

        // Call the method that calculates the lucky number and print it out.
        System.out.println("Lucky Number: " + luckyNumber(3));
        // Provide number 3 as an integer parameter
    }

}