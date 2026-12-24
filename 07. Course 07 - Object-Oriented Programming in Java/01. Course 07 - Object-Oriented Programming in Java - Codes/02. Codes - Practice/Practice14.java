class Car {

    String model;
    int year;

    // Define the constructor to initialize the car's model and year.
    Car(String model, int year) {

        this.model = model;
        this.year = year;

    }

    String displayInfo() {

        return "Model: " + model + ", Year: " + year;

    }

}

class Practice14 {

    public static void main(String[] args) {

        // Create a Car object using the constructor
        Car myCar = new Car("Thunder", 2021);
        // This should print the car's info
        System.out.println(myCar.displayInfo());

    }

}