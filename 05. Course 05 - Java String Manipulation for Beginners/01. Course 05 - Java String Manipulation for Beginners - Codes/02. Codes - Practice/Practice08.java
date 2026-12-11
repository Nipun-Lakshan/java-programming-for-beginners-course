public class Practice08 {

    public static void main(String[] args) {

        String studentName = "Lucy";
        int mathScore = 88;
        int scienceScore = 91;
        int historyScore = 76;

        // Using "printf" to format and print the report card directly to the console
        System.out.printf("| %-10s | %-7s | %-7s | %-7s |\n", "Name", "Math", "Science", "History");
        System.out.printf("| %-10s | %-7d | %-7d | %-7d |\n", studentName, mathScore, scienceScore, historyScore);

    }

}