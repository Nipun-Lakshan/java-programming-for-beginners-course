public class StringOperations {

    public static void main(String[] args) {

        // 01. Concatenate Two Strings
        String hello = "Hello, ";
        String world = "World!";
        System.out.println(hello + world);

        // 02. Concatenate Using StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append("Hello, ");
        sb.append("World!");
        System.out.println(sb.toString());

        // 03. Compare Two Strings - equals()
        String firstWord = "Hello";
        String secondWord = "Hello";
        boolean areEqual = firstWord.equals(secondWord);
        System.out.println(areEqual);

        // 04. Compare Two Strings - compareTo()
        firstWord = "Apple";
        secondWord = "Banana";
        int comparisonResult = firstWord.compareTo(secondWord);
        // Result: -1, 0 or 1 depending on the comparison
        System.out.println(firstWord + " is less than " + secondWord + "? Comparison result: " + comparisonResult);

        // 05. Important String Methods: length()
        String word = "Hello";
        int length = word.length();
        System.out.println("Length of '" + word + "' is: " + length);

        // 06. Important String Methods: substring()
        String sentence = "Hello, World!";
        word = sentence.substring(0, 5);
        System.out.println("Substring of '" + sentence + "' is: " + word);

        // 07. Important String Methods: toUpperCase() and toLowerCase()
        word = "Hello";
        String lowerCaseWord = word.toLowerCase();
        String upperCaseWord = word.toUpperCase();
        System.out.println("Lowercase: " + lowerCaseWord);
        System.out.println("Uppercase: " + upperCaseWord);

        // 08. Important String Methods: trim()
        sentence = " Hello, World!   ";
        String trimmedSentence = sentence.trim(); // "Hello, World!"
        System.out.println("Trimmed sentence: '" + trimmedSentence + "'");

    }
}