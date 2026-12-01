public class Practice18 {

    public static void main(String[] args) {

        String[] daysOfWeek = { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday" };
        String[] mealsOfTheDay = { "Breakfast", "Lunch", "Dinner" };

        // Outer loop for days of the week
        for (int i = 0; i < daysOfWeek.length; i++) {
            // Inner loop for each meal of the day
            for (int j = 0; j < mealsOfTheDay.length; j++) {
                System.out.println("Day: " + daysOfWeek[i] + ", Meal: " + mealsOfTheDay[j]);
            }
        }

    }

}