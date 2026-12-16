public class SearchAndReplace {

    public static void main(String[] args) {

        // 01. indexOf() method
        String str = "Hello, CodeSignal learners!";
        System.out.println(str.indexOf("CodeSignal"));

        // 02. lastIndexOf() method
        str = "CodeSignal is fun. I love CodeSignal!";
        System.out.println(str.lastIndexOf("CodeSignal"));

        // 03. contains() method
        str = "Welcome to CodeSignal!";
        System.out.println(str.contains("CodeSignal"));

        // 04. replace() method
        str = "Apples are sweet. I love apples!";
        System.out.println(str.replace("apples", "oranges"));


    }

}