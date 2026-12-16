public class Functions {

    // 01. Java Function
    static int addTwoNumbers(int num1, int num2) {
        int sum = num1 + num2;
        return sum;
    }

    // 02. Java Procedure
    static void printGreeting(String name) {
        System.out.println("Hello " + name + ", Welcome to Java!");
    }

    public static void main(String[] args) {

        // 03. Function Calling
        int result = addTwoNumbers(5, 7);
        System.out.println("The sum is: " + result); // 12

        // 04. Function Calling with Arguments
        int result2 = addTwoNumbers(10, 20);
        System.out.println("Another sum is: " + result2); // 30

        // 05. Procedure Calling
        printGreeting("Explorer"); // Hello Explorer, Welcome to Java!

    }

}