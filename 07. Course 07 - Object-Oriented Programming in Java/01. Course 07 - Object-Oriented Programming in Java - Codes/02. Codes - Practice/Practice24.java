abstract class Animal {

    // Define an abstract `eat()` method with no parameters
    abstract void eat();

    // Each animal will implement this method

}

class Lion extends Animal {

    // Implement the `eat()` method to express
    void eat() {
        System.out.println("Lion is eating meat.");
    }

    // How a lion eats in the wild using a print statement.

}

class Practice24 {

    public static void main(String[] args) {

        Lion king = new Lion();
        king.eat(); // Output: Lion is eating meat.

    }

}