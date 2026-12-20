import java.util.List;

import java.util.ArrayList;

public class Practice17 {

    static double average(int a, int b) {

        return (a + b) / 2.0; // calculates the average of two numbers

    }

    static List<Double> calculateResults(int a, int b) {

        List<Double> results = new ArrayList<>();
        double avg = average(a, b);
        results.add(avg);
        // Add the square of the average to the results list
        results.add((avg * avg));
        return results; // Return a List containing the average and the square of the average
    }

    public static void main(String[] args) {
        // Call calculateResults and print the average and square of the average.
        List<Double> results = calculateResults(5, 6);
        System.out.println("Average of 5 and 6: " + results.get(0));
        System.out.println("Sqaure of Average of 5 and 6: " + results.get(1));

    }
}