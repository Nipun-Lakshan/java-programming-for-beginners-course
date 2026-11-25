import java.util.*;

public class Practice16 {

    public static void main(String[] args) {

        // Create a new ArrayList to hold the starship crew members.
        List<String> crewMembers = new ArrayList<>();

        // Add the name of the captain to the crew list.
        crewMembers.add("Captain Nick");

        // Add the name of an engineer to the crew list.
        crewMembers.add("Engineer Bob");

        // Greet the captain using their position in the list.
        System.out.println(crewMembers.get(0) + ", You are welcome!");

        // Display the total number of crew members aboard the starship.
        System.out.println("Total Crew: - " + crewMembers.size());

    }

}