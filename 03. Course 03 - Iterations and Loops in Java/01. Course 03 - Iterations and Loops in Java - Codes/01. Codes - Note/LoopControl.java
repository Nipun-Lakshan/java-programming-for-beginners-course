public class LoopControl {

    public static void main(String[] args) {

        // 01. Break Statement
        for (int i = 0; i < 10; i++) {
            if (i == 7) {
                System.out.println("7 found! Break!");
                break;
            }
            System.out.println("Number: " + i);
        }
        System.out.println("");

        // 02. Continue Statement
        for (int j = 1; j <= 10; j++) {
            if (j == 4 || j == 7) {
                continue;
            }
            System.out.println("Admiring building number: " + j);
        }
        System.out.println("");

        // 03. Break and Continue in Nested Loops
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + ": ");
            for (int j = 1; j <= 5; j++) {
                if (i == 3 && j == 3) {
                    break;
                }
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println("");

        // 04. Continue in Nested Loops
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + ": ");
            for (int j = 1; j <= 5; j++) {
                if (i == 3 && j == 3) {
                    continue;
                }
                System.out.print(j + " ");
            }
            System.out.println();
        }

    }

}