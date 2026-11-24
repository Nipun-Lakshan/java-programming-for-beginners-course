public class Practice09 {
    
    public static void main(String[] args) {
        
        Integer accountBalanceBoxed = 12000;
        Integer withdrawAmountBoxed = 12000;
        
        if (accountBalanceBoxed.equals(withdrawAmountBoxed)) {
            
            System.out.println("Transaction Successful: Balance and Withdrawal amounts are equal.");

        } else {
            
            System.out.println("Transaction Failed: Balance and Withdrawal amounts are not equal.");
            
        }
        
    }
    
}