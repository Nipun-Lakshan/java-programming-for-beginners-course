public class Practice19 {
    
    static void checkEmployeeId(int employeeNumber) {
        
        try {
            
            int idCode = 1000 / employeeNumber; // May cause ArithmeticException if employeeNumber is 0
            System.out.println("Employee ID is valid: " + idCode);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: Employee number cannot be zero.");
        }
        
    }
  
    public static void main(String[] args) {
        
        checkEmployeeId(0); // Pass a 0 to simulate division by zero scenario
        
    }
    
}