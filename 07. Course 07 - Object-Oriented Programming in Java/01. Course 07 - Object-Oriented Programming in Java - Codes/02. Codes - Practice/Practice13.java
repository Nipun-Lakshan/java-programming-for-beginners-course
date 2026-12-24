class Car {

    String model;
    int year;

    // Car class constructor with model and year
    Car(String model, int year) {

        this.model = model;
        this.year = year;

    }

}

class Practice13 {

    public static void main(String[] args) {

        // Create a Car object called 'myCar' using the constructor
        Car myCar = new Car("Toyota Camry", 2021);
        System.out.println("Model: " + myCar.model + " - Year: " + myCar.year);

    }

}