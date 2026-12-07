public class Practice11 {
    
    public static void main(String[] args) {

        int planetDistances[] = {58, 108, 150}; // Distances in millions of kilometers
        int totalDistance = 0;
        
        for (int i = 0; i < planetDistances.length; i++) {
            totalDistance += planetDistances[i];
        }
        
        double averageDistance = (double)totalDistance / planetDistances.length;
        
        System.out.println("The average distance of the planets from the sun is: " + averageDistance + " million kilometers");
    
    }
    
}