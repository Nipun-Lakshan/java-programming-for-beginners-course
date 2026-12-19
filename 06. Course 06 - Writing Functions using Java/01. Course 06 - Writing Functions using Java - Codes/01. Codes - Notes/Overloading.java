public class Overloading {

    // Function 01
    static void print(int number) {

        System.out.println("Printing an integer: " + number);
        // Outputs: Printing an integer: 10

    }

    // Function 02
    static void print(String string) {

        System.out.println("Printing a string: " + string);
        // Outputs: Printing a string: Hello world!

    }

    // Function 03
    static int add(int a, int b) {

        return a + b;

    }

    // Function 04
    static int add(int a, int b, int c) {

        return a + b + c;

    }

    public static void main(String[] args) {

        // Calling Two Functions with Same Name but Different Parameters
        print(10);
        // Output: "Printing an integer: 10"
        print("Hello world!");
        // Output: "Printing a string: Hello world!"

        // Calling Two Functions with Same Name but Different Number of Parameters
        System.out.println(add(1, 2));
        // Outputs: 3
        System.out.println(add(1, 2, 3));
        // Outputs: 6

    }

}