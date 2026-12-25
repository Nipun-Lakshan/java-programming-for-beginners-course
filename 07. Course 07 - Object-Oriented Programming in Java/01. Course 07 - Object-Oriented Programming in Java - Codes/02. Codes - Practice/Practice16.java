class Vehicle {

    private String engineStatus = "off"; // Encapsulated vehicle's engine attribute

    public String getEngineStatus() { // Getter for engine status

        return engineStatus; // Returns current engine status

    }

    public void setEngineStatus(String status) { // Setter for engine status

        this.engineStatus = status; // Updates engine status

    }

}

class Practice16 {

    public static void main(String[] args) {

        Vehicle car = new Vehicle(); // Creating a new vehicle object, car.
        car.setEngineStatus("on"); // Starting the car's engine
        System.out.println("The engine is " + car.getEngineStatus()); // Displaying the engine status

    }

}