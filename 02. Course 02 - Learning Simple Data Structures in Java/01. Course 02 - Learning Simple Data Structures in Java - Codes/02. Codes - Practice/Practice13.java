import java.util.*;

public class Practice13 {

    public static void main(String[] args) {

        List<Float> temperatures = new ArrayList<>();
        temperatures.add(18.5f);
        temperatures.add(17.3f);
        temperatures.add(19.0f);

        // Increase yesterday's temperature by 1.1 degrees
        float newTemp = temperatures.get(1) + 1.1f;
        temperatures.set(1, newTemp);

        System.out.println("New temperatures: " + temperatures);
        
    }

}