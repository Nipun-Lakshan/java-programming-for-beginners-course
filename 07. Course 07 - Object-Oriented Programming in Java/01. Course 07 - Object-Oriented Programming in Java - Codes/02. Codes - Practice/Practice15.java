class Car {

    // Declare attributes for model and color
    String model;
    String color;

    // Create a constructor to initialize model and color
    Car(String model, String color) {

        this.model = model;
        this.color = color;

    }

}

class Practice15 {

    public static void main(String[] args) {

        // Create a Car object with your chosen model and color, then print out its
        // details
        Car car = new Car("Toyota V6", "White");
        System.out.println("Model : " + car.model + "\nColour: " + car.color);

    }

}