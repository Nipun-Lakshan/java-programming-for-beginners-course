public class Practice08 {

    public static void main(String[] args) {

        // Using class types with auto-boxing
        Integer accountBalance = 15000;
        Integer depositAmount = 5000;

        // Check if the deposit amount equals 5000
        if (depositAmount.equals(5000)) {

            accountBalance = accountBalance + depositAmount;
            System.out.println("New account balance: " + accountBalance);

        }

    }

}