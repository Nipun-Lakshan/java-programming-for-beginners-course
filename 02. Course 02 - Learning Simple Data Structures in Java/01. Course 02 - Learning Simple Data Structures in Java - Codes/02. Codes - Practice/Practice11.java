public class Practice11 {
    
    public static void main(String[] args) {
        
        // Declare an Integer variable for account balance and initialize it with a value
        Integer accountBalance = 50000;
        
        // Declare a primitive int variable for the withdrawal amount and initialize it with a value
        int withdrawalAmount = 1000;
        
        // Perform a withdrawal by subtracting the withdrawal amount from the account balance (consider auto-unboxing and auto-boxing)
        accountBalance = accountBalance - withdrawalAmount;
        
        // Print the new account balance as a string
        System.out.println("Account Balance : " + accountBalance);
        
    }
    
}