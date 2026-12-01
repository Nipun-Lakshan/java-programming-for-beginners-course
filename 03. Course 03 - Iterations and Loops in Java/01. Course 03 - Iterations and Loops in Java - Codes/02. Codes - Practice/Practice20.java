public class Practice20 {

    public static void main(String[] args) {

        // Create an array containing the names of each meal of the day
        String[] meals = { "Breakfast", "Lunch", "Dinner" };

        // Create an array containing the names of tasks for meal planning
        String[] tasks = { "Plan", "Cook" };

        // Use a nested loop to iterate over each meal and its associated tasks
        for (String meal : meals) {
            // Loop through the tasks and output "<Task> <Meal>", e.g. "Plan Breakfast"
            for (int i = 0; i < tasks.length; i++) {
                System.out.println(tasks[i] + " " + meal);
            }
        }
    }

}