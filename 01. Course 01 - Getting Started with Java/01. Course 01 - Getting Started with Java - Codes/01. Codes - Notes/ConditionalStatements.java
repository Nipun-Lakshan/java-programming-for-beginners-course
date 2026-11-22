public class ConditionalStatements {

    public static void main(String[] args) {

        // 01. If-Else Statement
        int oxygenLevel = 78; // The level of oxygen on the planet

        if (oxygenLevel > 20) {
            System.out.println("Planet has breathable air!"); // Oxygen level is suitable
        } else {
            System.out.println("Oxygen level too low!"); // Oxygen level is not high enough
        }

        // 02. Else-If Statement
        oxygenLevel = 58;

        if (oxygenLevel > 70) {
            System.out.println("Excellent Oxygen level!");
        } else if (oxygenLevel > 50) {
            System.out.println("Oxygen level is acceptable.");
        } else {
            System.out.println("Oxygen level is too low!");
        }

        // 03. Switch Statement
        int planetNumber = 3; // The chosen planet number

        switch (planetNumber) {
            case 1:
                System.out.println("Gearing up for Planet 1!"); // Case for planet 1
                break;
            case 2:
                System.out.println("Preparing for Planet 2!"); // Case for planet 2
                break;
            case 3:
                System.out.println("Get ready for Planet 3!"); // Case for planet 3
                break;
            default:
                System.out.println("Resting at the spaceship."); // Default case
        }

        // 04. Ternary Operator
        boolean detection = true; // Whether a signal can be detected

        String message = detection ? "Signal detected, safe to land!" : "No signal detected, abort mission!";
        System.out.println(message); // Prints: "Signal detected, safe to land!"

    }

}