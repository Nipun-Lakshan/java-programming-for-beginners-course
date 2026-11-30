public class Practice12 {

    public static void main(String[] args) {

        // Report the area of rock samples that are multiples of 4
        int rockSample = 1;
        while (rockSample <= 8) {
            if (rockSample % 4 == 0) {
                System.out.println("Rock sample " + rockSample + " is suitable for analysis.");
            }
            rockSample++;
        }

    }

}