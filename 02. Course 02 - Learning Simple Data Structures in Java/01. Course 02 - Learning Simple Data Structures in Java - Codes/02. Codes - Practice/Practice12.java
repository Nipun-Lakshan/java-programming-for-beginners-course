import java.util.ArrayList;
import java.util.List;

public class Practice12 {

    public static void main(String[] args) {

        List<String> crewJobs = new ArrayList<>();
        crewJobs.add("Navigator"); // Adding a crew job
        crewJobs.add("Scientist"); // Adding another crew job

        // Access and print the job of the first crew member
        System.out.println("First job in the crew: " + crewJobs.get(0));

        // Finding out and printing the number of jobs
        System.out.println("Total jobs in the crew: " + crewJobs.size());

    }

}