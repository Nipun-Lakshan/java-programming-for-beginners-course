public class Practice32 {

    public static void main(String[] args) {

        // Define a variable to store the comet's speed in km/s
        int cometSpeed = 42;

        // The ternary operator to decide what action to take based on the comet's speed
        String decision = cometSpeed < 50 ? "Chasing comet!" : "Comet too fast, let it go!";

        // Print out the action to take
        System.out.println("Action: " + decision);

    }

}