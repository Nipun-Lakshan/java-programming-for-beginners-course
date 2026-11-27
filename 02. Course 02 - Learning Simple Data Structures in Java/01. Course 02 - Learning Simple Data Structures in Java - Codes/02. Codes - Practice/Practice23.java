import java.util.HashSet;

public class Practice23 {

    public static void main(String[] args) {

        HashSet<String> celestialBodies = new HashSet<>();

        celestialBodies.add("Planet");
        celestialBodies.add("Dwarf Planet");
        celestialBodies.add("Moon");
        celestialBodies.add("Asteroid Belt");

        // Remove the "Asteroid Belt" from the HashSet
        celestialBodies.remove("Asteroid Belt");

        System.out.println(celestialBodies);

    }

}