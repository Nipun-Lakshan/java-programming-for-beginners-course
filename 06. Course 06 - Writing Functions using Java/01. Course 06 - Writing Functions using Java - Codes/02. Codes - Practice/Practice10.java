public class Practice10 {
    
    // Welcome an employee using their name
    static void welcomeEmployee(String name){
        
        System.out.println("Welcome, " + name + "! ");
        
    }
    
    // Welcome an employee using their name and day of the week
    static void welcomeEmployee(String name, String dayOfWeek){
        
        System.out.println("Welcome, " + name + "! Today is " + dayOfWeek + ".");
        
    }
    
    public static void main(String[] args) {
        
        // Test with just a name
        welcomeEmployee("Vikum");
        
        // Test with a name and day of the week
        welcomeEmployee("Vikum", "Monday");
        
    }
    
}