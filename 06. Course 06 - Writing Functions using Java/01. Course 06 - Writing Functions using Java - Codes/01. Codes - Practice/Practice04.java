public class Practice04 {

    static void bakeCookies(int batchCount) {

        System.out.println("Baking " + batchCount + " batches cookies!");

    }

    static int sellCookies(int batchCount, int cookiesPerBatch) {

        return (batchCount * cookiesPerBatch); // Returns the total number of cookies

    }

    public static void main(String[] args) {

        bakeCookies(3); // Assuming each batch has the same number of cookies
        int totalCookies = sellCookies(3, 10); // Selling 3 batches, 10 cookies each
        System.out.println("Total cookies sold: " + totalCookies);

    }

}