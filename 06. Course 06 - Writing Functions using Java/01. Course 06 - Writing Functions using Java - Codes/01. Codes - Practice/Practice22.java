public class Practice22 {

    static void checkEmployeeAge(int age) {

        // Add code that checks if the employee is under 18
        if (age < 18) {

            // Throw an IllegalArgumentException exception with a message if the employee is
            // underage
            throw new IllegalArgumentException("Employee is underage.");

        }

        System.out.println("Employee is in correct age!");

    }

    public static void main(String[] args) {

        // Here, we're trying to check the validity of the employee's age.
        try {
            checkEmployeeAge(16); // This will throw an exception as the age is not valid

        } catch (IllegalArgumentException e) {
            // Add code to catch the exception and print a message with the error.
            System.out.println("Caught an exception: " + e.getMessage());

        }

    }

}