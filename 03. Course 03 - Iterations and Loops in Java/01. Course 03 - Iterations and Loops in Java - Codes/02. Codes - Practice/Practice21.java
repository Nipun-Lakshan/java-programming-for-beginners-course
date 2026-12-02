public class Practice21 {
    
    public static void main(String[] args) {
        
        for (int spin = 1; spin <= 10; spin++) {
            
            if (spin == 5) {
                continue;
            }
            if (spin == 9) {
                break;
            }
            System.out.println("The carousel has spun " + spin + " times");
        }
        
    }
    
}