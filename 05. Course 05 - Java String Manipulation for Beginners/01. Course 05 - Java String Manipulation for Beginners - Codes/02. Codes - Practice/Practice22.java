public class Practice22 {

    public static void main(String[] args) {

        // Quote by Frank Zappa about books needing formatting
        String quote = "So many books, so little time.";

        // Split the quote into words using space as the delimiter
        String[] words = quote.split(" ");

        // Join the words into a sentence
        String joinedQuote = String.join(" ", words);

        // Remove the comma from the joined sentence
        String formattedQuote = joinedQuote.replace(",", "");

        // Print the formatted quote
        System.out.println(formattedQuote); // prints "So many books so little time."

    }

}