public class Practice07 {

    public static void main(String[] args) {

        // Create a formatted String for a students grade report.
        String studentName = "Alice";
        int mathsGrade = 85;
        int scienceGrade = 90;
        int artGrade = 75;

        // Format and print the report card for the student
        String reportCard = String.format("| %-14s | %-3d | %-3d | %-3d |",
                studentName, mathsGrade, scienceGrade, artGrade);
        System.out.println("|----------------------------------|");
        System.out.println("| Name           | Mth | Sci | Art |");
        System.out.println("|----------------------------------|");
        System.out.println(reportCard);
        System.out.println("|----------------------------------|");

    }

}