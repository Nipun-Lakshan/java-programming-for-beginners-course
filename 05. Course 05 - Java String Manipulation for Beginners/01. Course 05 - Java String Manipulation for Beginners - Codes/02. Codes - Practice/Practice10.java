public class Practice10 {

    public static void main(String[] args) {

        // Academic report card formatted display for a student
        String studentName = "Leo";
        String subject1 = "History"; // TODO: Align this subject to the left with a width of 9
        String subject2 = "Math";
        String subject3 = "Science";
        int grade1 = 87;
        int grade2 = 75; // TODO: Format this grade to align to the right, adding spaces to the left to a
                         // width of 7
        int grade3 = 92;

        // Use of String formatting to align text and numbers neatly
        System.out.printf("| %-9s | %-7s | %-7s | %-7s |\n", "Student", subject1, subject2, subject3);
        System.out.printf("| %-9s | %7d | %7d | %7d |\n", studentName, grade1, grade2, grade3);
        System.out.printf("| %-9s | %7d | %7d | %7d |\n", "Vikum", 7, 85, 100);

    }

}