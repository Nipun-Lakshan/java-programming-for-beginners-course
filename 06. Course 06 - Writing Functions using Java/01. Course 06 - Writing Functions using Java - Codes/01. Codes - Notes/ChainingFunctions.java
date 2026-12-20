import java.util.*;

public class ChainingFunctions {

    // 01. Function Chaining - Example 01
    public static int doubleNumber(int number) {

        return number * 2; // doubles the input

    }

    public static int addFive(int number) {

        return number + 5; // adds 5 to the input

    }

    public static int doubleAndAddFive(int number) {

        return addFive(doubleNumber(number)); // calls doubleNumber first, then addFive

    }

    // 02. Function Chaining - Example 02
    static int sum(int a, int b) {

        return a + b; // returns the sum

    }

    static double sqrt(int number) {

        return Math.sqrt(number); // returns the square root

    }

    // 03. Function Chaining - Example 03
    static List<Integer> throwDice() {

        Random rand = new Random();
        return Arrays.asList(rand.nextInt(6) + 1, rand.nextInt(6) + 1); // returns a list of two element the dice throws

    }

    static double sqrtOfSum(int a, int b) {

        return sqrt(sum(a, b)); // calls sum first, then sqrt

    }

    public static void main(String[] args) {

        // 01. Call Function Chaining - Example 01
        int result = doubleAndAddFive(10); // should return 25 (10 * 2 + 5)
        System.out.println("Result of doubleAndAddFive(10): " + result); // 25

        // 02. Call Function Chaining - Example 02
        double sqrtResult = sqrtOfSum(9, 16); // should return 5.0 (sqrt(9 + 16))
        System.out.println("Result of sqrtOfSum(9, 16): " + sqrtResult); // 5.0

        // 03. Call Function Chaining - Example 03
        List<Integer> diceThrows = throwDice(); // should return a list of two random numbers between 1 and 6
        System.out.println("Result of throwDice(): " + diceThrows); // e.g.,

    }

}