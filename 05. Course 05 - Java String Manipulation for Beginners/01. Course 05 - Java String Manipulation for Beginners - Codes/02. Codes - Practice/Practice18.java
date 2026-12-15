public class Practice18 {

    public static void main(String[] args) {

        // A message in an online chat room:
        String message = "Java is fun, but please refrain from using bad words.";

        // Moderating the chat by finding and replacing inappropriate language:
        String moderatedMessage = message.replace("bad words", "****");

        // Do one more change to replace "refrain" with "avoid"
        moderatedMessage = moderatedMessage.replace("refrain", "avoid");
        
        // Display the moderated message:
        System.out.println(moderatedMessage);

    }

}