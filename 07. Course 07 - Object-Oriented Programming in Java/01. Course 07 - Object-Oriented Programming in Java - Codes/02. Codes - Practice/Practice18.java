class Car {

    private String model;
    @SuppressWarnings("unused")
    private int year;

    public Car(String model, int year) {

        this.model = model;
        this.year = year;

    }

    public String getModelName() {

        return model;
    }

    public void setModelName(String model) {

        this.model = model;

    }

}

class Practice18 {

    public static void main(String[] args) {

        Car car = new Car("Tesla Model X", 2022);
        System.out.println("Model: " + car.getModelName());

    }
}