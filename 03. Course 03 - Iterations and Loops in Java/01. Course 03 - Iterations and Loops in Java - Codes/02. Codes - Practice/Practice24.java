public class Practice24 {

    public static void main(String[] args) {

        // Amusement Park Rides Carousel
        int totalRides = 10;
        int ride = 1;

        while (ride <= totalRides) {

            // Skip the closed ride #4
            if (ride == 4) {
                ride++;
                continue;
            }

            System.out.println("Enjoying ride number: " + ride);

            // Take a break and exit the carousel ride loop after ride #7
            if (ride == 7) {
                break;
            }

            ride++;

        }

    }

}