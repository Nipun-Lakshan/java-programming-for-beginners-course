import java.util.Arrays;

import java.util.List;

public class Practice16 {

    static List<Integer> diceRoll() {

        int roll1 = (int) (Math.random() * 6) + 1; // simulates a dice roll
        int roll2 = (int) (Math.random() * 6) + 1;
        return Arrays.asList(roll1, roll2);

    }

    public static void main(String[] args) {

        List<Integer> rolls = diceRoll();
        System.out.println("Dice rolls: " + rolls);

    }

}