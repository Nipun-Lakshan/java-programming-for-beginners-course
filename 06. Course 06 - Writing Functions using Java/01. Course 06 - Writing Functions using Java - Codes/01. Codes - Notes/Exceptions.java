public class Exceptions {

    static void greet(String name) {

        if (name == null) {

            throw new IllegalArgumentException("Name cannot be null");
        }
        System.out.println("Hi, " + name);

    }

    public static void processArray() {
        int[] numbers = { 1, 2, 3 };
        System.out.println(numbers[5]);
    }

    public static void throwRuntimeException() {

        throw new RuntimeException("This is a RuntimeException");

    }

    public static void throwException() throws Exception {

        throw new Exception("This is an Exception"); // Exception thrown here

    }

    public static void main(String[] args) {

        // 01. Throwing an Exception
        greet("John"); // Output: Hi, John
        // greet(null); // throws an Exception and interrupts the program's execution

        // 02. Try-Catch Block
        int[] numbers = { 1, 2, 3 };

        try {

            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("That index does not exist in the array. Error: " + e.getMessage());

        }

        // 03. Exception Propagation
        // processArray(); // Throws an Exception.

        // 04. Throwing a RuntimeException
        // throwRuntimeException();

    }

}
