public class Practice06 {

    public static void main(String[] args) {

        // Declare a string variable for the book title and initialize it with your
        // favorite book's title.
        String bookTitle = "Harry Potter";

        // Declare a string variable for the book author's name.
        String author = "J. K. Rowling";

        // Concatenate the book title, the word 'by', and the author's name into one
        // string.
        String concatenateString = bookTitle + " by " + author; // For example: Cosmic Java by Raj Comet

        // Convert the entire string to uppercase - this way we obtain the catalog entry
        // name
        String upperCaseString = concatenateString.toUpperCase();

        // Calculate the length of the entire string.
        int length = concatenateString.length();

        // Print out the catalog entry in uppercase and its character length.
        System.out.println("Catalog Entry: " + upperCaseString);
        System.out.println("Character Length: " + length);

    }

}