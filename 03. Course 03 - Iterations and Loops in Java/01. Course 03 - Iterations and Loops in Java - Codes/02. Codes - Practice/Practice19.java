public class Practice19 {

    public static void main(String[] args) {

        String[] meals = { "Breakfast", "Lunch", "Dinner" };
        String[] tasks = { "Plan", "Cook" };

        for (String meal : meals) {
            // Loop through the tasks and output "<Task> <Meal>", e.g. "Plan Breakfast"
            for (int i = 0; i < tasks.length; i++) {
                System.out.println(tasks[i] + " " + meal);
            }
        }

    }

}