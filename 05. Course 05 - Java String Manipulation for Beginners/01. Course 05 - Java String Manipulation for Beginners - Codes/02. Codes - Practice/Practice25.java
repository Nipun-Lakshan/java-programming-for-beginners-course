public class Practice25 {
    
    public static void main(String[] args) {
        
        String bookQuote = "To be or not to be that is the question";

        // Use the split method to divide the quote into individual words and store them in an array.
        String words [] = bookQuote.split(" ");

        // Replace the last word ("question") with the word "boolean"
        words[9] = "boolean";
        
        // Use the join method to recreate the quote from the array of words.
        String formattedQuote = String.join(" ", words);

        System.out.println(formattedQuote); // Should print "To be or not to be that is the boolean"
        
    }
    
}