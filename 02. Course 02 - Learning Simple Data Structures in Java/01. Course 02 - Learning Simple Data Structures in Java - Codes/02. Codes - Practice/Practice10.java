public class Practice10 {
    
    public static void main(String[] args) {
        
        // Define a bank account balance as a primitive type
        float accountBalancePrimitive = 1000.75f;
        
        // Convert the primitive account balance to a class type and assign it
        Float accountBalanceClass = accountBalancePrimitive;

        // Print the class type balance to the console
        System.out.println("Account Balance: " + accountBalanceClass.toString());
        
        // Print the length of the string representation of the class type balance
        System.out.println("Length: " + accountBalanceClass.toString().length());
    
    }
    
}