public class Practice08 {

    static String checkNumber(int number) {

        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }

    }

    static String checkNumber(double number) {
        // This function should to the same as `checkNumber(int)`, but now for `double`
        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    public static void main(String[] args) {
        System.out.println(checkNumber(10)); // Positive
        System.out.println(checkNumber(-0.5)); // Negative
        System.out.println(checkNumber(0)); // Zero
        System.out.println(checkNumber(0.0)); // Zero
        System.out.println(checkNumber(0.1)); // Positive
    }
}