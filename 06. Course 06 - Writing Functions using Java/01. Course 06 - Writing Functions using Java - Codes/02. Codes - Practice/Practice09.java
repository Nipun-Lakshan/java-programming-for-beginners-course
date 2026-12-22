public class Practice09 {
  
    // Print with overloading for different office tool names
    static void printToolName(String toolName) {
      
        System.out.println("The name of the tool is: " + toolName);
        
    }
    
    // Overload the printToolName function to accept a toolName and its quantity.
    static void printToolName(String toolName, int noOfUnits) {
      
        System.out.println("The office has " + noOfUnits +  " units of " + toolName);
        
    }
    
    // Print how many units of the tool the office has.

    public static void main(String[] args) {
      
      printToolName("Stapler");
      // The below call should print "The office has 2 units of Whiteboard"
      printToolName("Whiteboard", 2);
    }
}