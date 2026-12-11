public class Practice02 {
    
    public static void main(String[] args) {
        
        String bookTitle1 = "The Cosmic Code";
        String bookTitle2 = "Quantum Cosmos";

        System.out.println("Book titles are: \"" + bookTitle1 + "\" and \"" + bookTitle2 + "\"");
        System.out.println("Titles are the same? " + bookTitle1.equals(bookTitle2));
        System.out.println("Alphabetical comparison result: " + bookTitle1.compareTo(bookTitle2));
        
    }
    
}