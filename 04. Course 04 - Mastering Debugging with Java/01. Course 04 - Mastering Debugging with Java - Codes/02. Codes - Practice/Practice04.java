public class Practice04 {

    public static void main(String[] args) {

        int value = 3;

        String spaceMessage = value == 3 ? null : "Hey, this is a message from Space!";

        if (spaceMessage == null) {
            System.out.println("No Message Available!");
        }

        else {
            System.out.println(spaceMessage.length());
        }

    }

}
