public class Practice20 {

    public static void main(String[] args) {

        String chatMessage = "Java is cool! But sometimes, java can be challenging.";

        // Add a condition to check if "chatMessage" contains the word "java"
        if (chatMessage.toLowerCase().contains("java")) {
            // Add a line to replace all occurrences of this word "java" with "Java"
            chatMessage = chatMessage.replace("java", "Java");
        }

        System.out.println(chatMessage);

    }

}