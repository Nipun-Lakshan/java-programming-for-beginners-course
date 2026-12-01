public class Practice17 {

    public static void main(String[] args) {

        String[] meals = { "Breakfast", "Lunch", "Dinner" };
        String[] tasks = { "Plan", "Cook", "Eat" };

        int i = 0;
        int j = 0;
        while (i < meals.length) {
            System.out.println("For " + meals[i] + ":");
            while (j < tasks.length) {
                System.out.println("- " + tasks[j]);
                j++;
            }
            i++;
            j = 0;
        }

    }

}