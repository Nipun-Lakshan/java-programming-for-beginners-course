public class Practice09 {

    public static void main(String[] args) {

        String studentName = "Alex";
        int mathGrade = 85;
        int scienceGrade = 90;
        int artGrade = 75;

        String reportCard = String.format("Student: %s | Math: %d | Science: %d | Art: %d",
                studentName, mathGrade, scienceGrade, artGrade);

        System.out.println(reportCard);

    }

}