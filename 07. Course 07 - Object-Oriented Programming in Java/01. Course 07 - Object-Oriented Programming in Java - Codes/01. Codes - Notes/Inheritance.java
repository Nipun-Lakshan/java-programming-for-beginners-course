// Define an Interface
interface FootballPlayer {

    void dribble();

    void pass();

    void shoot();

}

class Forward implements FootballPlayer {

    // Dribbling like a forward player
    public void dribble() {

        System.out.println("Dribbling forward...");

    }

    // Passing pattern of a forward player
    public void pass() {

        System.out.println("Passing to a teammate...");

    }

    // How a forward player takes a shot
    public void shoot() {

        System.out.println("Shooting towards the goal...");

    }

}

abstract class Animal {

    // How the animal eats
    abstract void eat();

    void breathe() { // All animals breathe
        System.out.println("Breathing...");

    }

}

class Lion extends Animal {

    void eat() { // Lion's way of eating

        System.out.println("Eating meat...");

    }

}

class Giraffe extends Animal {

    void eat() { // Giraffe's way of eating

        System.out.println("Eating leaves...");

    }

}

class Dog extends Animal {

    @Override
    void eat() {

        System.out.println("eating dog food...");

    }

    void bark() {

        System.out.println("barking...");

    }

}

class Inheritance {

    public static void main(String[] args) {

        Dog dog = new Dog();
        dog.eat(); // Prints: eating dog food...

    }

}