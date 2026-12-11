public class Practice04 {
    
    public static void main(String[] args) {
        
        String bookTitle = "Cosmic Java";
        String modifiedTitle = bookTitle.toUpperCase().substring(0, 6) + " Adventures";
        String anotherBookTitle = "COSMOS Java";
        
        System.out.println(anotherBookTitle);       
        System.out.println(modifiedTitle);
        
        if (modifiedTitle.equals(anotherBookTitle)) {
            System.out.println("Both titles are the same.");
        } else {
            System.out.println("Titles are different.");
        }
        
    }
    
}