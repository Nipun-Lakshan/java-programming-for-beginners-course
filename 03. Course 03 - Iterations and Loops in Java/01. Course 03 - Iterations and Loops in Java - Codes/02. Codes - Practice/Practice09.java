public class Practice09 {

    public static void main(String[] args) {

        int liftoffCount = 5;
        while (liftoffCount > 0) {
            System.out.println("Current Countdown: " + liftoffCount);
            liftoffCount--;
        }

        int orbitsCompleted = 0;
        do {
            System.out.println("Count of Completed Orbits: " + orbitsCompleted);
            orbitsCompleted++;
        } while (orbitsCompleted <= 1);

    }

}