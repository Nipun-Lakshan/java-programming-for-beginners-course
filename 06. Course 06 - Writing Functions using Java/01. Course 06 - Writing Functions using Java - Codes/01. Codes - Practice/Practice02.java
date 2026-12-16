public class Practice02 {

    static int averagePerBatch(int batch1, int batch2) {

        return (batch1 + batch2) / 2;

    }

    public static void main(String[] args) {

        // Represents the Average Number of Cakes per Batch
        int averageCakes = averagePerBatch(10, 20);
        System.out.println("Average number of cakes per batch is: " + averageCakes);

    }

}