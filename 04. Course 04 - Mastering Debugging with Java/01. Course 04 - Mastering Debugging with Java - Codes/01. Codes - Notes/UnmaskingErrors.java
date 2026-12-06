public class UnmaskingErrors {

    @SuppressWarnings("unused")
    public static void main(String[] args) {

        // 01. Error 01: Missing semicolon
        // System.out.println("Hello, Java Galaxy")

        // Fix the Issue: Add a semicolon at the end of the statement
        System.out.println("Hello, Java Galaxy");

        // 02. Error 02: Variable Declaration Error [Typo]
        int myVariable = 100;
        // System.out.println(myVarible);

        // Fix the Issue: Correct the variable name to match the declaration
        System.out.println(myVariable);

        // 03. Error 03: Missing Symbols
        // int x = 10 // missing semicolon (;)

        // Fix the Issue: Add a semicolon at the end of the statement
        int x = 10;
        System.out.println(x);

        // 04. Error 04: Illegal Type Usage
        // String number = 10;

        // Fix the Issue: Use the correct type for the variable
        int number = 10;

        // 04. Error 04: Illegal Start Type Usage

        // public class Main {
        // public static void main(String[] args) {
        // public static void anotherMain() { }
        // }

    }

}