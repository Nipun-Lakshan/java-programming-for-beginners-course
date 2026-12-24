class Car {

    String model;
    String color;
    int year;

    // Constructor with parameters
    Car(String model, String color, int year) {
        this.model = model;
        this.color = color;
        this.year = year;
    }

    // Add an overloaded constructor here
    Car(String model, int year) {
        this.model = model;
        this.year = year;
        this.color = "White";
    }

}

class Practice12 {

    public static void main(String[] args) {

        Car myCar = new Car("Sedan", "Red", 2021);
        System.out.println(myCar.model + " - " + myCar.color + "   - " + myCar.year); // prints: Sedan - Red - 2021

        // Create a new class instance calling the newly created constructor, and print
        // all class attributes
        Car car = new Car("Prius", 2021);
        System.out.println(car.model + " - " + car.color + " - " + car.year);

    }

}