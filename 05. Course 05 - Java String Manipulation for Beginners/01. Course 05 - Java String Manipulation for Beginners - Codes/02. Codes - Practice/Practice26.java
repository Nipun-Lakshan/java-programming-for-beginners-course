public class Practice26 {
    
    public static void main(String[] args) {
        
        String quote = "To be, or not to be: that is the question.";

        // Split the quotation into an array of words
        String words [] = quote.split(" ");

        // Use String.join() to concatenate the last three words into a short snippet
        String shortString = String.join(" ", new String []{words[7], words[8], words[9]});

        // Print out the snippet of the joined three last words
        System.out.println(shortString);
        
    }
    
}