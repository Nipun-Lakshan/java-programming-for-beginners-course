import java.util.*;

public class Practice14 {

    public static void main(String[] args) {

        List<String> starshipCrew = new ArrayList<>();
        starshipCrew.add("Captain Kirk");
        starshipCrew.add("Spock");
        starshipCrew.add("Dr. McCoy");

        // Replace 'Spock' with 'Scotty'
        starshipCrew.set(1, "Scotty");

        System.out.println("Welcome aboard the Starship, our crew members are: " + starshipCrew);

    }

}