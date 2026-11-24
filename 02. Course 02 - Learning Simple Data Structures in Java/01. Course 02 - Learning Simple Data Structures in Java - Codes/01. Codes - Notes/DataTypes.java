public class DataTypes {

    @SuppressWarnings("unused")
    public static void main(String[] args) {

        // 01. Primitive Types in Java
        int myAge = 10;
        float pi = 3.14f;
        char firstInitial = 'A';

        // 02. Reference Types in Java
        Integer ageObject = 10;
        Float piObject = 3.14f;
        Character initialObject = 'A';

        // 03. Auto-boxing and Unboxing
        int a = 10;
        Integer aBoxed = a;
        System.out.println(aBoxed);

        Integer bBoxed = 20;
        int b = bBoxed;
        System.out.println(b);

        // 04. Use of Class Types
        Integer numInt = 10;
        System.out.println(numInt.toString());
        System.out.println(numInt.toString().length());

        // int numPrim = 10;
        // System.out.println(numPrim.toString());
        // System.out.println(numPrim.length());

        // 05. Value Comparison
        int x = 5;
        int y = 5;
        System.out.println(x == y);

        Integer X = 500;
        Integer Y = 500;

        System.out.println(X == Y);
        System.out.println(X.equals(Y));
        System.out.println(X.intValue() == Y.intValue());

    }

}