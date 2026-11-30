public class Practice14 {

    public static void main(String[] args) {

        int[] temperatures = { 21, 19, 20, 22, 18, 17, 19 };

        for (int temp : temperatures) {
            
            if (temp >= 18 && temp <= 22) {
                System.out.println(temp + " degrees - Good Day for a Spacewalk.");
            }
            else{
                System.out.println(temp + " degrees - Better Stay inside the Station.");
            }
            
        }
        
    }
    
}