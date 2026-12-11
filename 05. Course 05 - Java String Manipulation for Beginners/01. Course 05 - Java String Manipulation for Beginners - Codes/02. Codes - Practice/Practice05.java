public class Practice05 {
    
    public static void main(String[] args) {
        
        String author = "J.K. Rowling";
        String title = "Harry Potter";
        
        // Concatenate title and author in uppercase using + operator and store it in catalogEntry.
        String catalogEntry = title.toUpperCase() + " BY " + author.toUpperCase();
        // Print out the catalog display, replacing the last word "ROWLING" with "R...".
        System.out.println(catalogEntry.substring(0, 22) + "...");
        // The output should be: HARRY POTTER BY J.K. R...
        
    }
    
}