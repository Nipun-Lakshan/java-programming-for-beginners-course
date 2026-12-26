class Practice25 {

    public static void main(String[] args) {

        Giraffe g = new Giraffe();
        g.eat();
        g.breathe();

    }

}

// Create an abstract class named 'Animal'. It should have an abstract method
// 'eat' and a concrete method 'breathe'.
abstract class Animal {

    abstract void eat();

    void breathe() {

        System.out.println("Breathing....");

    }

}

// Create a class named 'Giraffe' that extends 'Animal'. Provide an
// implementation for the 'eat' method.
class Giraffe extends Animal {

    @Override
    void eat() {

        System.out.println("Giraffe is eating leaves.");

    }

}