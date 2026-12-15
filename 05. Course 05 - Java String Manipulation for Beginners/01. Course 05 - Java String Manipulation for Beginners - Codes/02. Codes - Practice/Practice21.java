public class Practice21 {

    public static void main(String[] args) {

        String message = "The quick brown fox jumps over the lazy dog.";

        String forbiddenWord = "lazy";

        // Check if the message contains the forbidden word.
        if (message.toLowerCase().contains(forbiddenWord)) {
            // If it does, replace the forbidden word with "****".
            message = message.replace(forbiddenWord, "****");
        }

        // Print the censored message.
        System.out.println(message);

    }

}