class Car {

    private String model;
    private int year;

    public String getModel() {

        return model;

    }

    public void setModel(String newModel) {

        model = newModel;

    }

    // Write a method to return the car's year
    public int getYear() {

        return year;

    }

    // Write a method to assign a new year to the car
    public void setYear(int newYear) {

        year = newYear;

    }
}

class Practice19 {

    public static void main(String[] args) {

        Car myCar = new Car();
        myCar.setModel("Tesla Model S");

        // Set the car year. Assume year is 2022
        myCar.setYear(2022);

        // Display the car model and year
        System.out.println("Car Model: " + myCar.getModel());
        System.out.println("Car Year : " + myCar.getYear());

    }

}