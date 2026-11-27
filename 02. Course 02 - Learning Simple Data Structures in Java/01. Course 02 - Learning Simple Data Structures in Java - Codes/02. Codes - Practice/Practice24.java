import java.util.*;

public class Practice24 {
    
    public static void main(String[] args) {
        
        HashSet<String> planets = new HashSet<>();
        planets.add("Earth");
        planets.add("Mars");
        planets.add("Venus");
        
        // Check if "Mars" is part of the HashSet
        System.out.println("Is Mars an Element of Planets Hashset? " + planets.contains("Mars"));
        
    }
    
}