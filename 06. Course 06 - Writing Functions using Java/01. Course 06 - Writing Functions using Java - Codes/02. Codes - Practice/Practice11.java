public class Practice11 {
    
    public static void main(String[] args) {
        
        // Given a square's side length, calculate its area using the Math.pow function
        double sideLength = 5;
        double area = Math.pow(sideLength, 2);

        // Output the area of the square as a double
        String info = "The area of the square with side length " + sideLength + " is " + area + " square units.";
        System.out.println(info);
        
    }
    
}