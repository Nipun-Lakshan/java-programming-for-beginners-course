abstract class Animal { // An example of an abstract class

    void breathe() {

        System.out.println("Breathing...");

    }

    abstract void eat();

}

class Lion extends Animal { // Class extending an abstract class

    void eat() {

        System.out.println("Eating meat...");

    }

}

class Practice23 { // Main class to demonstrate the functionality

    public static void main(String[] args) {

        Lion simba = new Lion(); // Creating an instance of Lion
        simba.breathe(); // Inherited from Animal class
        simba.eat(); // Supposed to implement an abstract method from Animal class

    }

}