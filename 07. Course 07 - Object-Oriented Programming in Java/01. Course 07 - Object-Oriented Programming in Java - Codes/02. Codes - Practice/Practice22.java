// Main class named 'Practice22'
class Practice22 {

    public static void main(String[] args) {

        Zebra zebra = new Zebra();
        zebra.eat();

        Lion lion = new Lion();
        lion.eat();

    }

}

// 'Animal' Interface
interface Animal {

    // Define Eat Method
    public void eat();

}

// 'Zebra' class
class Zebra implements Animal {

    // Implement the 'eat' method for 'Zebra'
    public void eat() {

        System.out.println("Eating tall grass in the savanna...");

    }

}

// 'Lion' class
class Lion implements Animal {

    // Implement the 'eat' method for 'Lion'
    public void eat() {

        System.out.println("Eating meat...");

    }

}