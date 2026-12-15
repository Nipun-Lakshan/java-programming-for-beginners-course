import java.util.Arrays;

public class SplitAndJoin {

    public static void main(String[] args) {

        // 01. String Splitting in Java
        String sentence = "I love programming";

        // Split it into individual words
        String[] words = sentence.split(" ");
        System.out.println(Arrays.toString(words));

        // 02. String Joining in Java
        String[] words1 = { "programming", "I", "love" };

        // Let's join the words into a new sentence
        String sentence1 = String.join(" ", words1);
        System.out.println(sentence1);

        // 03. Split and Join Together
        String sentence2 = "I love programming";
        // Split the sentence into words
        String[] words2 = sentence2.split(" ");

        // Swap the first and third words
        String tempWord = words2[0];
        words2[0] = words2[2];
        words2[2] = tempWord;

        // Join the words back into a sentence
        String newSentence = String.join(" ", words2);

        System.out.println(newSentence);

        // 04. Join Statements in Java
        System.out.println(String.join(" ", "See", "how", "you", "can", "join", "any", "number", "of", "words!"));

    }

}