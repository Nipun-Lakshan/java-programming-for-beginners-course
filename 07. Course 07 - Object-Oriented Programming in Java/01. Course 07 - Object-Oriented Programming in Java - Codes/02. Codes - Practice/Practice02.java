class Car {

    void startEngine() {
        System.out.println("Vroom! The car engine starts.");
    }

    void stopEngine() {
        System.out.println("The car engine stops.");
    }

}

class Practice02 {

    public static void main(String[] args) {

        // Create an object of the Car class
        Car car = new Car();

        // Calling the startEngine method on the car object
        car.startEngine();
        car.stopEngine();

    }

}