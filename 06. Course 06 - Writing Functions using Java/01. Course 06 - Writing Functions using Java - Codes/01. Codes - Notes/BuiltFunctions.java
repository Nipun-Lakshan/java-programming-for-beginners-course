import java.util.Arrays;

public class BuiltFunctions {

    public static void main(String[] args) {

        // Math functions in action
        System.out.println(Math.max(5, 10)); // prints 10
        System.out.println(Math.pow(3, 2)); // prints 9.0
        System.out.println(Math.sqrt(16)); // prints 4.0
        System.out.println(Math.random()); // prints a random number

        // String functions at work
        String str1 = "Hello", str2 = " World!";
        System.out.println(str1.length()); // prints 5
        System.out.println(str1.charAt(1)); // prints 'e'
        System.out.println(str2.substring(1, 4)); // prints 'Wor'
        System.out.println(str1.concat(str2)); // prints 'Hello World!'
        System.out.println(str1.equals(str2)); // prints false

        // Array functions used
        int[] arr = { 7, 2, 10, 5, 3 };
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr)); // prints '[2, 3, 5, 7, 10]'s

    }

}