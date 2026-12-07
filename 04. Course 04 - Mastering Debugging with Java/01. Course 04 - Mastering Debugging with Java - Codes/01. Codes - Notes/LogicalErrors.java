public class LogicalErrors {

    public static void main(String[] args) {

        // 01. Logical Error
        int width = 5;
        int height = 10;
        // int area = width + height; // Logical Error
        int area = width * height; // Corrected One
        System.out.println("Area of the rectangle: " + area);

        // 02. Array Index Out of Bounds Error
        int[] numbers = { 1, 2, 3, 4, 5 };
        // for (int i = 1; i <= numbers.length; i++) { # One Off Error
        for (int i = 0; i < numbers.length; i++) { // Corrected One
            System.out.println(numbers[i]);
        }

        // 03. Infinite Loop Error
        int number = 0;
        while (number < 10) {
            System.out.println(number);
            // Missing increment statement
            number++; // Corrected One
        }

        // 04. Division by Zero Error
        int a = 5;
        int b = 5;
        int divisor = a - b;
        int dividend = 5;
        // int quotient = dividend / divisor; // Division by Zero Error
        if (divisor != 0) {
            int quotient = dividend / divisor; // Corrected One
            System.out.println("Quotient: " + quotient);
        } else {
            System.out.println("Error: Division by zero is not allowed.");
        }

    }

}