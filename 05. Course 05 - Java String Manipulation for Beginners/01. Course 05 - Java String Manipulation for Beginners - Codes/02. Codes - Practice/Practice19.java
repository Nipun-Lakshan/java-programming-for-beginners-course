public class Practice19 {

    public static void main(String[] args) {

        String chatMessage = "I love coding with CodeSignal!! :-) Coding is fun :-)";

        String moderatedMessage = chatMessage.replace(":-)", "[smiley]");

        System.out.println(moderatedMessage);

    }

}