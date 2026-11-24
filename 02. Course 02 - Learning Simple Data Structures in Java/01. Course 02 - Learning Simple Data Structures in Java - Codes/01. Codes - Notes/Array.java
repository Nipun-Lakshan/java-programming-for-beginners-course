import java.util.Arrays;

public class Array {

    @SuppressWarnings("unused")
    public static void main(String[] args) {

        // 01. Understand Arrays
        int[] numbers = { 10, 20, 30, 40, 50 };

        // 02. Creation of Array in Java
        int[] a;
        a = new int[5];
        a = new int[] { 1, 2, 3, 4, 5 };

        // 03. Shorter Form of Array Creation
        int[] b = new int[] { 1, 2, 3, 4, 5 };
        int[] c = { 1, 2, 3, 4, 5 };

        // 04. Accessing Array Elements
        int[] d = { 1, 2, 3, 4, 5 };
        System.out.println(d[0]);
        System.out.println(d[2]);
        // System.out.println(d[5]); ## Error - there is no such element in the array

        // 05. Array Properties and Methods
        int[] k = { 1, 2, 3, 4, 5 };
        System.out.println(k.length);
        System.out.println(k[k.length - 1]);

        // 06. Array Printing
        int[] g = { 1, 2, 3, 4, 5 };
        System.out.println(g); // Output: Not the Expected One!
        System.out.println(Arrays.toString(g));

        // 07. 2D array of 3 arrays
        int[][] spaceships = { { 8, 2, 7, 9 }, { 3, 4, 1, 2 }, { 3, 8, 6, 7 } };
        System.out.println(spaceships[1][0]);
        System.out.println(spaceships[2][3]);

        // 08. Simple Way of Multi-Dimensional Array Creation
        int[][] spaceship;
        spaceship = new int[3][4];
        spaceship[1][0] = 5;

    }

}