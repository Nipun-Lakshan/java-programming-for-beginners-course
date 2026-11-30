public class Practice13 {

    public static void main(String[] args) {

        int spaceProbeDistance = 0;
        int day = 1;

        while (day <= 30) {

            if (day % 3 == 0) {
                spaceProbeDistance += 3;
                System.out.println("Day " + day + ": Increased thruster burn. Distance: " + spaceProbeDistance);
            }

            else {
                spaceProbeDistance += 1;
                System.out.println("Day " + day + ": Standard thruster burn. Distance: " + spaceProbeDistance);
            }

            day++;

        }

    }

}