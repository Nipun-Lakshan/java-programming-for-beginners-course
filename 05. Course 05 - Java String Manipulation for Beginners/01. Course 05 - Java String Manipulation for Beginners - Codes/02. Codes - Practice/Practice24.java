public class Practice24 {
    
    public static void main(String[] args) {
        
        // A list of words to form a book-related sentence
        String[] words = {"books", "are", "the", "treasure"};

        // Joining the words to form a grammatical sentence with a period at the end
        String sentence = String.join(" ", words) + ".";

        // Printing the sentence
        System.out.println(sentence);
        
        // Now let's rearrange the sentence to say "treasure books are the"
        String[] rearrangedWords = {words[3], words[0], words[1], words[2]};

        // Joining the rearranged words
        String rearrangedSentence = String.join(" ", rearrangedWords);

        // Printing the rearranged sentence
        System.out.println(rearrangedSentence);
        
    }
    
}