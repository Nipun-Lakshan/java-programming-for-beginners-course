public class Practice21 {

    static void validateAge(int age) {

        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }

    }

    public static void main(String[] args) {

        try {
            validateAge(-5);

        } catch (IllegalArgumentException e) {
            System.out.println("Caught an exception: " + e.getMessage());

        }

    }

}