public class Practice06 {

    public static void main(String[] args) {

        // A "while" loop to count up to 5 stars like a sensor detecting celestial
        // objects
        int starsCounted = 0;
        while (starsCounted < 5) {
            System.out.println("Star " + (starsCounted + 1) + " spotted!");
            starsCounted++;
        }

        // A "do-while" loop to simulate automatic space probe activation
        // and power reserve management
        int probeBattery = 3;
        do {
            System.out.println("Space probe is active. Checking systems. Battery level: " + probeBattery);
            probeBattery--;
        } while (probeBattery > 0);

    }

}