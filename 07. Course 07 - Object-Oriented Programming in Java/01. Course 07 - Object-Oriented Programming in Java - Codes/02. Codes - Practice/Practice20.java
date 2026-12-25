class Car {

    // Declare private attributes for the Car class (model name as a String, year as
    // an int)
    private String model;
    private int year;

    // Define a public getter method for the model name
    public String getModelName() {

        return model;

    }

    // Define a public setter method for the model name
    public void setModelName(String model) {

        this.model = model;

    }

    // Define a public getter method for the year
    public int getYear() {

        return year;

    }

    // Define a public setter method for the year
    public void setYear(int year) {

        this.year = year;

    }

}

class Practice20 {

    public static void main(String[] args) {

        Car myCar = new Car();

        // Set the model name of myCar to "Tesla Model S"
        myCar.setModelName("Tesla Model S");

        // Set the year of myCar to 2021
        myCar.setYear(2021);

        // Print the model name and year of myCar to the console
        System.out.println("Car Model Name: " + myCar.getModelName());
        System.out.println("Car Year      : " + myCar.getYear());

    }

}