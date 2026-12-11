public class Practice03 {

    public static void main(String[] args) {

        String bookTitle = "Cosmic Java";
        String anotherTitle = "Astronomy for Dummies";
        int titleComparison = bookTitle.compareTo(anotherTitle);

        // Output the comparison result
        if (titleComparison < 0) {
            System.out.println("'" + bookTitle + "' comes before '" + anotherTitle + "' alphabetically");
        } else if (titleComparison > 0) {
            System.out.println("'" + anotherTitle + "' comes before '" + bookTitle + "' alphabetically");
        } else {
            System.out.println("Two Strings are equal!");
        }

    }

}