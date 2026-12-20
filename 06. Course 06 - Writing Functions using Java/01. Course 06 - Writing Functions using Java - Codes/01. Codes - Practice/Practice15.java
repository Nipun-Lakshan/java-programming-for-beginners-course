import java.util.*;

public class Practice15 {
    
    public static void main(String[] args) {
        
        List<Integer> diceRolls = throwTwoDice();
        System.out.println(getHighestRoll(diceRolls));  // prints the higher number of two dice rolls
        
    }
    
    static List<Integer> throwTwoDice() {
        
        return Arrays.asList(rollDice(), rollDice());
        
    }
    
    static int rollDice() {
        
        return (int) (Math.random() * 6) + 1;
        
    }
    
    static int getHighestRoll(List<Integer> rolls) {
        
        return Math.max(rolls.get(0), rolls.get(1));
        
    }
    
}