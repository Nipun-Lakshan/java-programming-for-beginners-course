import java.util.ArrayList;
import java.util.List;

public class Practice15 {

    public static void main(String[] args) {

        // Define a new ArrayList to manage crew roles
        List<String> crewRoles = new ArrayList<>();

        // Add the role of the leader of a space mission ("Commander").
        crewRoles.add("Commander");

        // Add the role required for navigating and steering the spacecraft
        crewRoles.add("Navigator");
        crewRoles.add("Scientist");

        // Remove the role of the navigation expert ("Navigator") using its index
        // position.
        crewRoles.remove(1);

        // Print the new list of crew roles
        System.out.println(crewRoles); // Finish the code to see the output

    }

}