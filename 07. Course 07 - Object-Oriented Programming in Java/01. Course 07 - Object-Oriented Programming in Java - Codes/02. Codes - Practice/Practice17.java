class Vehicle {

    private String licensePlate;

    public String getLicensePlate() {

        return licensePlate;

    }

    public void setLicensePlate(String newPlate) {

        if (newPlate.equals("") || newPlate.equalsIgnoreCase("INVALID")) {

            // Complete the condition for "INVALID" and assign "UNKNOWN" if needed
            this.licensePlate = "UNKNOWN";

        } else {

            this.licensePlate = newPlate;

        }

    }

}

class Practice17 {

    public static void main(String[] args) {

        Vehicle myCar = new Vehicle();
        myCar.setLicensePlate("XYZ 1234");
        System.out.println(myCar.getLicensePlate());

    }

}