public class Practice23 {

    public static void main(String[] args) {

        int[] employeeIds = { 101, 102, 103 };

        try {

            // Try accessing an employee ID that might not exist in the array
            System.out.println("Empolyee ID: " + employeeIds[3]);

            // Catch the ArrayIndexOutOfBoundsException exception that occurs if the index
            // is out of bounds and print an error message
        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Caught an exception: " + e.getMessage());

        }

    }

}