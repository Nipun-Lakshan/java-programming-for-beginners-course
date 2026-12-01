public class Practice16 {

    public static void main(String[] args) {

        // Daily Meal Preparation Routine for Three Days
        String[] days = { "Monday", "Tuesday", "Wednesday" };
        String[] meals = { "Breakfast", "Lunch", "Dinner" };

        for (int i = 0; i < days.length; i++) {
            System.out.println("Day: " + days[i]);
            for (int j = 0; j < meals.length; j++) {
                System.out.println(" - Preparing " + meals[j]);
            }
        }

    }

}