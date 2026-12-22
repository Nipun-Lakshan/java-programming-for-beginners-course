public class Practice01 {

    static void displayBakingResult(int numOfCakes) {

        System.out.println("We baked " + numOfCakes + " delicious cakes!");

    }

    static int cookCookies(int batchCount, int cookiesPerBatch) {

        return batchCount * cookiesPerBatch;

    }

    public static void main(String[] args) {

        displayBakingResult(3);
        int totalCookies = cookCookies(5, 10);
        System.out.println("We cooked " + totalCookies + " yummy cookies!");

    }

}