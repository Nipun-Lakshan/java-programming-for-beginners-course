public class ComplexLoops {

    public static void main(String[] args) {

        // 01. Revising the For-Loop
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }

        // 02. Revising the While-Loop
        int i = 0;
        while (i < 5) {
            System.out.println(i);
            i++;
        }

        // 03. Revising Java Conditional Statements
        int asteroidsDistance = 10;

        if (asteroidsDistance > 15) {
            System.out.println("Navigate through the asteroids.");
        } else {
            System.out.println("Steer clear of the asteroids.");
        }

        // 04. Combining Loops and Conditional Statements
        for (i = 0; i < 6; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is even.");
            } else {
                System.out.println(i + " is odd.");
            }
        }

        // 05. Complex Looping with Conditional Statements
        i = 0;
        while (i < 7) {
            if (i % 3 == 0) {
                System.out.println(i + " is divisible by 3.");
            } else {
                System.out.println(i + " is not divisible by 3.");
            }
            i++;
        }

        // 06. Real Life Example 01
        String[] shoppingList = { "Potatoes", "Tomatoes", "Luxury Martian Rice" };
        boolean discount = true;

        for (String item : shoppingList) {
            if (item.equals("Luxury Martian Rice") && discount) {
                System.out.println("Buy " + item + " with discount.");
            } else if (!item.equals("Luxury Martian Rice")) {
                System.out.println("Buy essential " + item);
            } else {
                System.out.println("No discount. Skip " + item);
            }
        }

        // 07. Real Life Example 02
        int score = 0;
        int lifePoints = 5;

        while (lifePoints > 0) {
            boolean isAlienHit = Math.random() > 0.5;

            if (isAlienHit) {
                System.out.println("Alien vessel hit! +10 points");
                score += 10;
            } else {
                System.out.println("Missed! -1 life point");
                lifePoints -= 1;
            }
        }

        System.out.println("Game Over. Your score is " + score);

    }

}