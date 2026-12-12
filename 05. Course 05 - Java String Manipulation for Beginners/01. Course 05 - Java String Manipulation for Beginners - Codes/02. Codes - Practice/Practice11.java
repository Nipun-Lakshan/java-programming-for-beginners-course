public class Practice11 {

    public static void main(String[] args) {
        
        // Grading and report card formatting for a student
        String studentName = "Lucy";
        int mathGrade = 85;
        int scienceGrade = 90;
        int artGrade = 87;

        // Use String formatting to align the name and grades in a single line for a report card
        System.out.printf("| %-10s | %-5s | %-7s | %-6s |\n", "Name", "Math", "Science", "Art");
        System.out.printf("| %-10s | %5s | %7s | %6s |", studentName, mathGrade, scienceGrade, artGrade);
        // Outputs should look like this: | Name       | Math  | Science | Art    |
                                      
    }
    
}