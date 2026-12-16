public class Practice23 {

    public static void main(String[] args) {

        // Quote by Frank Zappa about books needing formatting
        String quote = "So many books, so little time.";

        // Split the quote into words using space as the delimiter
        String[] words = quote.split(" ");

        // Join the words using a comma to emphasize pause for an editorial effect
        String reformattedQuote = String.join(", ", words);

        // Print the reformatted quote
        System.out.println(reformattedQuote); // prints "So - many - books, - so - little - time."

    }

}