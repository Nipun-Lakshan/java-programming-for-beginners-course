public class NestedLoops {

    public static void main(String[] args) {

        // 01. Java Nested For Loop
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // 02. Java Nested WhileLoops
        int i = 5;
        while (i > 0) {
            int j = i;
            while (j > 0) {
                System.out.print(j + " ");
                j--;
            }
            System.out.println();
            i--;
        }
        System.out.println();

        // 03. Java Advanced Nested Loops
        int[][] intArray = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        for (i = 0; i < intArray.length; i++) {
            for (int j = 0; j < intArray[i].length; j++) {
                System.out.print(intArray[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

        // 04. 2D Array Search using Nested Loops
        int searchNumber = 7;
        boolean isFound = false;

        for (i = 0; i < intArray.length; i++) {
            for (int j = 0; j < intArray[i].length; j++) {
                if (intArray[i][j] == searchNumber) {
                    System.out.println("Number " + searchNumber + " found at [" + i + ", " + j + "]");
                    isFound = true;
                }
            }
        }

        if (!isFound) {
            System.out.println("Number " + searchNumber + " not found in the array.");
        }

        //05. 

    }

}