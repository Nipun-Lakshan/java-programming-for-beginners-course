public class ErrorMessage {

    public static void main(String[] args) {

        // 01. Compilation Error: - Missing Double Quote
        // System.out.println("Hello, space travelers);

        // Corrected Syntax
        System.out.println("Hello, space travelers!");

        // 02. Runtime Error: - Array Index Out of Bounds
        int[] arr = { 1, 2, 3 };
        // System.out.println(arr[5]);

        // Corrected Syntax
        System.out.println(arr[2]);

    }

}