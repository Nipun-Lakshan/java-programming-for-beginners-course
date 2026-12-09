public class Practice15 {
    
    public static void main(String[] args) {
        
        int stellarSpeed = 5;
        int[] spaceRoutes = new int[]{8, 2, 4};
        
        try {
            // Trying to access an invalid index
            System.out.println(spaceRoutes[stellarSpeed]); 
        } // Handle an out-of-bounds access in the array
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid spaceRoute!");
        }
        finally{
            System.out.println("End of Programme");
        }
        
    }

}