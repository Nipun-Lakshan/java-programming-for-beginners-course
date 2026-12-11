public class StringFormatting {

    public static void main(String[] args) {

        // 01. String.format() in Java
        String name = "Tom";
        String greeting = String.format("Hello, %s!", name);
        System.out.println(greeting); // Prints: Hello, Tom!

        // 02. Formatting with Width and Precision
        int number = 123;
        double percentage = 90.32167;

        // "%5d" specifies a minimum width of 5 characters for an integer, adding extra
        // whitespaces to the beginning
        // "%-5d" is the same as "%5d", but whitespaces are now added to the end of the
        // number
        // "%.2f" limits the output to 2 decimal digits for a float number

        String formatted = String.format("Number: %5d, Percentage: %.2f", number, percentage);
        System.out.println(formatted); // Prints: Number: 123, Percentage: 90.32
        String formattedRight = String.format("Number: %-5d, Percentage: %.2f", number, percentage);
        System.out.println(formattedRight); // Prints: Number: 123 , Percentage: 90.32

        // 03. Padding and Aligning Strings
        number = 10;
        // "%05d" specifies the number will be returned with 5 characters in it, extra
        // digits will be filled with 0
        formatted = String.format("Number [%05d]", number);
        System.out.println(formatted); // Prints: Number [00010]

        // 04. "printf()" vs String.format()
        number = 123;
        System.out.printf("Number: [%05d]", number); // Prints: Number: [00123]

        // 05. Real World Example
        String header = String.format("| %-10s | %-5s | %-5s | %-5s |", "Name", "Math", "Sci", "Art");
        String johnData = String.format("| %-10s | %-5d | %-5d | %-5d |", "John", 78, 82, 94);
        String annaData = String.format("| %-10s | %-5d | %-5d | %-5d |", "Anna", 92, 87, 88);

        System.out.println(header); // Prints: | Name | Math | Sci | Art |
        System.out.println(johnData); // Prints: | John | 78 | 82 | 94 |
        System.out.println(annaData); // Prints: | Anna | 92 | 87 | 88 |

    }

}