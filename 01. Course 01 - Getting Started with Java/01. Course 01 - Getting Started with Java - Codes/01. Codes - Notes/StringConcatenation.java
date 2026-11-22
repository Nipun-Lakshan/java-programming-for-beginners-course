public class StringConcatenation {

    public static void main(String[] args) {

        // 01. Using the + operator to concatenate strings
        String firstName = "Neil";
        String lastName = "Armstrong";

        // Concatenation operation
        String fullName = firstName + " " + lastName;

        // Output: Neil Armstrong
        System.out.println(fullName);

        // 02. Using the + operator to concatenate strings and numbers
        String name = "Alice";
        int apples = 5;

        // The '+' operator handles the 'int' type as well
        String message = name + " has " + apples + " apples.";

        // Output: Alice has 5 apples.
        System.out.println(message);

        // 03. Using the concat() method to concatenate strings
        String str1 = "Hello, ";
        String str2 = "World!";

        // Using 'concat' method
        String combinedStr = str1.concat(str2);

        // Output: Hello, World!
        System.out.println(combinedStr);

        // 04. Using StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append("Hello, ").append("World!");
        sb.append(" What ").append("a wonderful ").append("day out there!");

        // Output: Hello, World! What a wonderful day out there!
        System.out.println(sb.toString());

    }

}